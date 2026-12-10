package view;

import java.awt.*;
import java.time.*;
import java.time.format.TextStyle;
import java.util.Locale;
import javax.swing.*;

public final class DatePickerDialog {
    private DatePickerDialog() {}

    public static LocalDate seleccionar(Component padre) {
        Window ventana = SwingUtilities.getWindowAncestor(padre);
        JDialog dialogo = new JDialog(ventana, "Seleccionar fecha de nacimiento", Dialog.ModalityType.APPLICATION_MODAL);
        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel encabezado = new JPanel(new BorderLayout(8, 0));
        JButton anterior = new JButton("‹");
        JButton siguiente = new JButton("›");
        JLabel mesAnio = new JLabel("", SwingConstants.CENTER);
        mesAnio.setFont(Estilo.NEGRITA);
        encabezado.add(anterior, BorderLayout.WEST);
        encabezado.add(mesAnio, BorderLayout.CENTER);
        encabezado.add(siguiente, BorderLayout.EAST);
        raiz.add(encabezado, BorderLayout.NORTH);
        JPanel calendario = new JPanel(new GridLayout(7, 7, 4, 4));
        raiz.add(calendario, BorderLayout.CENTER);
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelar = new JButton("Cancelar");
        pie.add(cancelar);
        raiz.add(pie, BorderLayout.SOUTH);

        LocalDate hoy = LocalDate.now();
        LocalDate inicial = LocalDate.of(2000, 1, 1);
        final LocalDate[] mes = {inicial.withDayOfMonth(1)};
        final LocalDate[] elegida = {null};
        Runnable dibujar = () -> {
            calendario.removeAll();
            mesAnio.setText(mes[0].getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "CO"))
                + " de " + mes[0].getYear());
            String[] dias = {"L", "M", "X", "J", "V", "S", "D"};
            for (String dia : dias) calendario.add(new JLabel(dia, SwingConstants.CENTER));
            int desplazamiento = mes[0].getDayOfWeek().getValue() - 1;
            for (int i = 0; i < desplazamiento; i++) calendario.add(new JLabel(""));
            for (int dia = 1; dia <= mes[0].lengthOfMonth(); dia++) {
                LocalDate fecha = mes[0].withDayOfMonth(dia);
                JButton boton = new JButton(String.valueOf(dia));
                boton.setEnabled(!fecha.isAfter(hoy));
                boton.addActionListener(e -> { elegida[0] = fecha; dialogo.dispose(); });
                calendario.add(boton);
            }
            calendario.revalidate(); calendario.repaint();
        };
        anterior.addActionListener(e -> { mes[0] = mes[0].minusMonths(1); dibujar.run(); });
        siguiente.addActionListener(e -> {
            LocalDate proximo = mes[0].plusMonths(1);
            if (!proximo.isAfter(hoy.withDayOfMonth(1))) { mes[0] = proximo; dibujar.run(); }
        });
        cancelar.addActionListener(e -> dialogo.dispose());
        dibujar.run();
        dialogo.setContentPane(raiz);
        dialogo.pack();
        dialogo.setMinimumSize(new Dimension(330, 300));
        dialogo.setLocationRelativeTo(padre);
        dialogo.setVisible(true);
        return elegida[0];
    }
}
