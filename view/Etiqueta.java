package view;

import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.JToggleButton;

public class Etiqueta extends JToggleButton {
    public Etiqueta(String texto) {
        super(texto);
        setFont(Estilo.PEQUENA);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color fondo = isSelected() ? Estilo.VERDE
            : (getModel().isRollover() ? new Color(0xD3E6F1) : new Color(0xE6EFF5));
        g2.setColor(fondo);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
        if (!isSelected()) {
            g2.setColor(new Color(0xB0C4D4));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, getHeight(), getHeight());
        }
        g2.dispose();
        setForeground(isSelected() ? Color.WHITE : Estilo.AZUL);
        super.paintComponent(g);
    }
}
