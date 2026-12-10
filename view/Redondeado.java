package view;

import java.awt.*;
import javax.swing.JPanel;

public class Redondeado extends JPanel {
    private final Color color;
    private final Color franja;
    private final int radio;

    public Redondeado(Color color, int radio, Color franja) {
        this.color = color;
        this.radio = radio;
        this.franja = franja;
        setOpaque(false);
    }

    public Redondeado(Color color, int radio) {
        this(color, radio, null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radio, radio);
        if (franja != null) {
            g2.setClip(new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radio, radio));
            g2.setColor(franja);
            g2.fillRect(0, 0, getWidth(), 5);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
