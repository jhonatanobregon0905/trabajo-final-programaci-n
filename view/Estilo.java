package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public final class Estilo {
    public static final String EMPRESA = "CrediNova";
    public static final String LEMA = "Créditos y nuevas oportunidades.";
    public static final Color AZUL = new Color(0x0B3C5D);
    public static final Color AZUL_CLARO = new Color(0x1B5E8C);
    public static final Color VERDE = new Color(0x1FA37A);
    public static final Color VERDE_CLARO = new Color(0xE3F6EF);
    public static final Color VERDE_OSCURO = new Color(0x0F6E56);
    public static final Color ROJO = new Color(0xC0392B);
    public static final Color ROJO_CLARO = new Color(0xFBE9E7);
    public static final Color FONDO = new Color(0xF4F7FA);
    public static final Color MENTA = new Color(0xBFE9DC);
    public static final Font TITULO = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font PEQUENA = new Font("Segoe UI", Font.BOLD, 12);

    private Estilo() {}

    public static JButton boton(String texto) {
        return new BotonRedondeado(texto, VERDE, 14);
    }

    public static void estilizarCampo(JTextField f) {
        f.setFont(TEXTO);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xB0BEC5)),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(PEQUENA);
        l.setForeground(new Color(0x37474F));
        return l;
    }

    public static Border margen(int arriba, int izq, int abajo, int der) {
        return BorderFactory.createEmptyBorder(arriba, izq, abajo, der);
    }

    public static JComponent logo(boolean sobreFondoOscuro, int tamano) {
        return new JComponent() {
            { setPreferredSize(new Dimension(tamano * 5, tamano + 10)); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(VERDE);
                g2.fillOval(5, 5, tamano, tamano);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(tamano / 10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int m = tamano / 4;
                g2.drawArc(5 + m, 5 + m, tamano - 2 * m, tamano - 2 * m, 50, 260);
                g2.setFont(new Font("Segoe UI", Font.BOLD, (int) (tamano * 0.5)));
                g2.setColor(sobreFondoOscuro ? Color.WHITE : AZUL);
                g2.drawString(EMPRESA, tamano + 15, 5 + (int) (tamano * 0.68));
            }
        };
    }
}
