package view;

import java.awt.*;
import javax.swing.JButton;

public class BotonRedondeado extends JButton {
    private final int radio;

    public BotonRedondeado(String texto, Color fondo, int radio) {
        super(texto);
        this.radio = radio;
        setBackground(fondo);
        setForeground(Color.WHITE);
        setFont(Estilo.NEGRITA);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color c = getBackground();
        if (getModel().isRollover()) {
            c = new Color(Math.min(255, c.getRed() + 22), Math.min(255, c.getGreen() + 22),
                Math.min(255, c.getBlue() + 22));
        }
        g2.setColor(c);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radio, radio);
        g2.dispose();
        super.paintComponent(g);
    }
}
