package controller;

import java.awt.Desktop;
import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import model.AuthService;
import model.ClienteRepositorio;
import model.ReglasPrestamo;
import view.FormatoCampos;
import view.LoginView;
import view.MainView;

public class AppController {
    private static final String URL_VIDEO = "https://www.youtube.com/"; 

    private final AuthService auth = new AuthService();
    private ClienteRepositorio repo = new ClienteRepositorio();
    private LoginView login;
    private MainView main;
    private int aprobadas = 0;
    private int rechazadas = 0;

    public void iniciar() {
        mostrarLogin();
    }

    private void mostrarLogin() {
        login = new LoginView();
        login.getBtnIngresar().addActionListener(e -> intentarLogin());
        login.setVisible(true);
    }

    private void intentarLogin() {
        if (auth.validar(login.getUsuario(), login.getClave())) {
            String usuario = login.getUsuario();
            login.dispose();
            mostrarPrincipal(usuario);
        } else {
            JOptionPane.showMessageDialog(login, "Usuario o contraseña incorrectos",
                "Error", JOptionPane.ERROR_MESSAGE);
            login.limpiar();
        }
    }

    private void mostrarPrincipal(String usuario) {
        main = new MainView(usuario);
        main.getBtnVideo().addActionListener(e -> abrirVideo());
        main.getBtnGuardar().addActionListener(e -> guardarCliente());
        main.getBtnQuienes().addActionListener(e -> main.mostrar(MainView.QUIENES));
        main.getBtnRegistro().addActionListener(e -> main.mostrar(MainView.REGISTRO));
        main.getBtnCerrar().addActionListener(e -> cerrarSesion());
        main.setVisible(true);
    }

    private void abrirVideo() {
        try {
            Desktop.getDesktop().browse(new URI(URL_VIDEO));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(main, "No se pudo abrir el video: " + ex.getMessage());
        }
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(main, mensaje, "Revise los datos", JOptionPane.ERROR_MESSAGE);
    }

    private double leerDinero(String texto) {
        String d = FormatoCampos.soloDigitos(texto);
        return d.isEmpty() ? -1 : Double.parseDouble(d);
    }

    private void guardarCliente() {
        String nombre = main.getNombre();
        String profesion = main.getProfesion();
        if (nombre.isEmpty()) { error("Escriba el primer nombre."); return; }
        if (profesion.isEmpty()) { error("Seleccione una profesión."); return; }

        // Fecha de nacimiento y edad
        LocalDate nacimiento;
        try {
            nacimiento = ReglasPrestamo.parsearFecha(main.getFecha());
        } catch (DateTimeParseException ex) {
            error("La fecha no es válida. Use el formato dd/mm/aaaa (por ejemplo 15/03/1998).");
            return;
        }
        LocalDate hoy = LocalDate.now();
        if (nacimiento.isAfter(hoy)) { error("La fecha de nacimiento no puede ser futura."); return; }
        int edad = ReglasPrestamo.calcularEdad(nacimiento, hoy);

        // Salarios
        double s1 = leerDinero(main.getSalario1());
        double s2 = leerDinero(main.getSalario2());
        double s3 = leerDinero(main.getSalario3());
        if (s1 < 0 || s2 < 0 || s3 < 0) { error("Escriba los 3 salarios."); return; }

        double promedio = (s1 + s2 + s3) / 3.0;
        String motivo = ReglasPrestamo.motivoRechazo(edad, promedio);
        boolean aprobado = motivo == null;

        if (!repo.guardar(nombre, main.getFecha(), profesion, promedio)) {
            error("Almacenamiento lleno.");
            return;
        }

        String prom = ReglasPrestamo.pesos(promedio);
        if (aprobado) {
            main.mostrarResultado("Promedio " + prom + "  -  Préstamo APROBADO", true);
            aprobadas++;
        } else {
            main.mostrarResultado("Préstamo RECHAZADO: " + motivo, false);
            rechazadas++;
        }
        main.agregarFila(nombre, edad, profesion, prom, aprobado ? "APROBADO" : "RECHAZADO");
        main.actualizarContadores(repo.getTotal(), aprobadas, rechazadas);
        main.limpiarFormulario();
    }

    private void cerrarSesion() {
        main.dispose();
        repo = new ClienteRepositorio();
        aprobadas = 0;
        rechazadas = 0;
        mostrarLogin();
    }
}
