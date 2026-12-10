package view;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class MainView extends JFrame {
    public static final String QUIENES = "quienes";
    public static final String REGISTRO = "registro";

    private final CardLayout cartas = new CardLayout();
    private final JPanel contenido = new JPanel(cartas);

    private final BotonRedondeado btnQuienes = menu("Quiénes somos");
    private final BotonRedondeado btnRegistro = menu("Registro de cliente");
    private final BotonRedondeado btnCerrar = menu("Cerrar sesión");
    private final JButton btnVideo = Estilo.boton("▶   Ver video corporativo");
    private final JButton btnGuardar = Estilo.boton("Guardar cliente");

    private final JTextField txtNombre = new JTextField();
    private final JTextField txtFecha = new JTextField();
    private static final String[] PROFESIONES =
        {"Estudiante", "Empleado", "Independiente", "Profesional", "Pensionado", "Otro"};
    private final List<Etiqueta> etiquetas = new ArrayList<>();
    private final ButtonGroup grupoProfesion = new ButtonGroup();
    private final JTextField txtSalario1 = new JTextField();
    private final JTextField txtSalario2 = new JTextField();
    private final JTextField txtSalario3 = new JTextField();

    private final JLabel lblResultado = new JLabel("Aún no hay solicitudes", SwingConstants.CENTER);
    private final JLabel lblTotal = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblAprobadas = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblRechazadas = new JLabel("0", SwingConstants.CENTER);

    private final DefaultTableModel modeloTabla =
        new DefaultTableModel(new Object[]{"Cliente", "Edad", "Profesión", "Promedio", "Estado"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

    public MainView(String usuario) {
        super(Estilo.EMPRESA + " - Gestión de clientes");
        contenido.setBackground(Estilo.FONDO);
        contenido.add(panelQuienesSomos(usuario), QUIENES);
        contenido.add(panelRegistro(), REGISTRO);

        JPanel root = new JPanel(new BorderLayout());
        root.add(menuLateral(), BorderLayout.WEST);
        root.add(contenido, BorderLayout.CENTER);
        setContentPane(root);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 820);
        setMinimumSize(new Dimension(900, 760));
        setLocationRelativeTo(null);
        mostrar(QUIENES);
    }

    private static BotonRedondeado menu(String texto) {
        BotonRedondeado b = new BotonRedondeado(texto, Estilo.AZUL, 12);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBorder(Estilo.margen(12, 16, 12, 16));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        return b;
    }

    private JPanel menuLateral() {
        JPanel m = new JPanel();
        m.setBackground(Estilo.AZUL);
        m.setLayout(new BoxLayout(m, BoxLayout.Y_AXIS));
        m.setBorder(Estilo.margen(18, 14, 18, 14));
        m.setPreferredSize(new Dimension(240, 100));
        JComponent logo = Estilo.logo(true, 34);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        m.add(logo);
        m.add(Box.createVerticalStrut(24));
        m.add(btnQuienes);
        m.add(Box.createVerticalStrut(6));
        m.add(btnRegistro);
        m.add(Box.createVerticalGlue());
        m.add(btnCerrar);
        return m;
    }

    private JPanel tarjeta(String titulo, String texto) {
        Redondeado b = new Redondeado(Color.WHITE, 18, Estilo.VERDE);
        b.setLayout(new BorderLayout(5, 6));
        b.setBorder(Estilo.margen(20, 20, 16, 20));
        JLabel t = new JLabel(titulo);
        t.setFont(Estilo.TITULO);
        t.setForeground(Estilo.AZUL);
        JTextArea a = new JTextArea(texto);
        a.setFont(Estilo.TEXTO);
        a.setLineWrap(true); a.setWrapStyleWord(true); a.setEditable(false);
        a.setOpaque(false);
        b.add(t, BorderLayout.NORTH);
        b.add(a, BorderLayout.CENTER);
        return b;
    }

    private JPanel panelQuienesSomos(String usuario) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilo.FONDO);
        p.setBorder(Estilo.margen(24, 28, 24, 28));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 0, 14, 0);

        Redondeado hero = new Redondeado(Estilo.AZUL, 22);
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(Estilo.margen(24, 26, 24, 26));
        JLabel h1 = new JLabel("Hola, " + usuario);
        h1.setFont(new Font("Segoe UI", Font.BOLD, 28));
        h1.setForeground(Color.WHITE);
        JLabel h2 = new JLabel(Estilo.LEMA);
        h2.setFont(Estilo.TEXTO);
        h2.setForeground(Estilo.MENTA);
        hero.add(h1);
        hero.add(Box.createVerticalStrut(4));
        hero.add(h2);

        c.gridy = 0; p.add(hero, c);
        c.gridy = 1; p.add(tarjeta("Nuestra misión",
            "Facilitar el acceso a préstamos de dinero de forma ágil, transparente y 100% digital, "
            + "apoyando los proyectos de nuestros clientes."), c);
        c.gridy = 2; p.add(tarjeta("Nuestra visión",
            "Ser en 2030 la empresa de préstamos digitales más confiable de Colombia, "
            + "reconocida por su innovación y servicio."), c);
        c.gridy = 3; c.fill = GridBagConstraints.NONE; c.anchor = GridBagConstraints.WEST;
        p.add(btnVideo, c);
        c.gridy = 4; c.weighty = 1; c.insets = new Insets(0, 0, 0, 0);
        p.add(Box.createVerticalGlue(), c);
        return p;
    }

    private JPanel estadistica(JLabel valor, String texto, Color colorValor) {
        Redondeado r = new Redondeado(Color.WHITE, 18);
        r.setLayout(new BorderLayout());
        r.setBorder(Estilo.margen(10, 10, 10, 10));
        valor.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valor.setForeground(colorValor);
        JLabel t = new JLabel(texto, SwingConstants.CENTER);
        t.setFont(Estilo.TEXTO);
        t.setForeground(new Color(0x607D8B));
        r.add(valor, BorderLayout.CENTER);
        r.add(t, BorderLayout.SOUTH);
        return r;
    }

    private void campo(JPanel p, String etiqueta, JComponent f, int x, int y, int ancho) {
        if (f instanceof JTextField) Estilo.estilizarCampo((JTextField) f);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x; c.gridy = y * 2; c.gridwidth = ancho;
        c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, x == 0 ? 0 : 8, 0, 0);
        p.add(Estilo.etiqueta(etiqueta), c);
        c.gridy = y * 2 + 1; c.insets = new Insets(2, x == 0 ? 0 : 8, 0, 0);
        p.add(f, c);
    }

    private void etiquetasProfesion(JPanel p, int fila) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = fila * 2; c.gridwidth = 2;
        c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, 0, 0, 0);
        p.add(Estilo.etiqueta("Profesión"), c);
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        fila2.setOpaque(false);
        for (String nombre : PROFESIONES) {
            Etiqueta e = new Etiqueta(nombre);
            grupoProfesion.add(e);
            etiquetas.add(e);
            fila2.add(e);
        }
        c.gridy = fila * 2 + 1; c.insets = new Insets(4, 0, 0, 0);
        p.add(fila2, c);
    }

    private JPanel panelRegistro() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Estilo.FONDO);
        p.setBorder(Estilo.margen(20, 28, 20, 28));

        // Estadísticas
        JPanel stats = new JPanel(new GridLayout(1, 3, 12, 0));
        stats.setOpaque(false);
        stats.add(estadistica(lblTotal, "Solicitudes", Estilo.AZUL));
        stats.add(estadistica(lblAprobadas, "Aprobadas", Estilo.VERDE));
        stats.add(estadistica(lblRechazadas, "Rechazadas", Estilo.ROJO));

        // Formulario
        Redondeado form = new Redondeado(Color.WHITE, 18, Estilo.VERDE);
        form.setLayout(new GridBagLayout());
        form.setBorder(Estilo.margen(18, 20, 16, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.anchor = GridBagConstraints.WEST;
        JLabel titulo = new JLabel("Nueva solicitud");
        titulo.setFont(Estilo.TITULO);
        titulo.setForeground(Estilo.AZUL);
        form.add(titulo, c);
        JPanel campos = new JPanel(new GridBagLayout());
        campos.setOpaque(false);
        campo(campos, "Primer nombre", txtNombre, 0, 0, 1);
        campo(campos, "Fecha de nacimiento (dd/mm/aaaa)", txtFecha, 1, 0, 1);
        etiquetasProfesion(campos, 1);
        campo(campos, "Salario mes 1 (COP)", txtSalario1, 0, 2, 1);
        campo(campos, "Salario mes 2 (COP)", txtSalario2, 1, 2, 1);
        campo(campos, "Salario mes 3 (COP)", txtSalario3, 0, 3, 2);
        FormatoCampos.fecha(txtFecha);
        FormatoCampos.moneda(txtSalario1);
        FormatoCampos.moneda(txtSalario2);
        FormatoCampos.moneda(txtSalario3);
        c.gridy = 1; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        form.add(campos, c);
        c.gridy = 2; c.insets = new Insets(14, 0, 0, 0);
        form.add(btnGuardar, c);

        // Resultado
        lblResultado.setFont(Estilo.NEGRITA);
        lblResultado.setOpaque(true);
        lblResultado.setBackground(new Color(0xECEFF1));
        lblResultado.setForeground(new Color(0x546E7A));
        lblResultado.setBorder(Estilo.margen(12, 10, 12, 10));
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblResultado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        JPanel arriba = new JPanel();
        arriba.setOpaque(false);
        arriba.setLayout(new BoxLayout(arriba, BoxLayout.Y_AXIS));
        arriba.add(stats);
        arriba.add(Box.createVerticalStrut(12));
        arriba.add(form);
        arriba.add(Box.createVerticalStrut(12));
        arriba.add(lblResultado);

        // Tabla
        JTable tabla = new JTable(modeloTabla);
        tabla.setFont(Estilo.TEXTO);
        tabla.setRowHeight(26);
        tabla.setShowVerticalLines(false);
        tabla.getTableHeader().setFont(Estilo.NEGRITA);
        tabla.getTableHeader().setBackground(Estilo.AZUL);
        tabla.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0xCFD8DC)), "Solicitudes registradas",
            0, 0, Estilo.NEGRITA, Estilo.AZUL));
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setPreferredSize(new Dimension(300, 140));

        p.add(arriba, BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    /** Muestra una sección y resalta su botón en verde. */
    public void mostrar(String nombre) {
        cartas.show(contenido, nombre);
        btnQuienes.setBackground(QUIENES.equals(nombre) ? Estilo.VERDE : Estilo.AZUL);
        btnRegistro.setBackground(REGISTRO.equals(nombre) ? Estilo.VERDE : Estilo.AZUL);
        repaint();
    }

    public JButton getBtnQuienes() { return btnQuienes; }
    public JButton getBtnRegistro() { return btnRegistro; }
    public JButton getBtnCerrar() { return btnCerrar; }
    public JButton getBtnVideo() { return btnVideo; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public String getNombre() { return txtNombre.getText().trim(); }
    public String getFecha() { return txtFecha.getText().trim(); }
    public String getProfesion() {
        for (Etiqueta e : etiquetas) if (e.isSelected()) return e.getText();
        return "";
    }
    public String getSalario1() { return txtSalario1.getText().trim(); }
    public String getSalario2() { return txtSalario2.getText().trim(); }
    public String getSalario3() { return txtSalario3.getText().trim(); }

    public void mostrarResultado(String texto, boolean aprobado) {
        lblResultado.setText(texto);
        lblResultado.setForeground(aprobado ? Estilo.VERDE_OSCURO : Estilo.ROJO);
        lblResultado.setBackground(aprobado ? Estilo.VERDE_CLARO : Estilo.ROJO_CLARO);
    }

    public void actualizarContadores(int total, int aprobadas, int rechazadas) {
        lblTotal.setText(String.valueOf(total));
        lblAprobadas.setText(String.valueOf(aprobadas));
        lblRechazadas.setText(String.valueOf(rechazadas));
    }

    public void agregarFila(String nombre, int edad, String profesion, String promedio, String estado) {
        modeloTabla.addRow(new Object[]{nombre, edad, profesion, promedio, estado});
    }

    public void limpiarFormulario() {
        for (JTextField t : new JTextField[]{txtNombre, txtFecha, txtSalario1, txtSalario2, txtSalario3})
            t.setText("");
        grupoProfesion.clearSelection();
    }
}
