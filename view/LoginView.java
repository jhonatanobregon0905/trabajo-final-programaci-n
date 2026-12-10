package view;

import java.awt.*;
import javax.swing.*;

public class LoginView extends JFrame {
    private final JTextField txtUsuario = new JTextField(18);
    private final JPasswordField txtClave = new JPasswordField(18);
    private final JButton btnIngresar = Estilo.boton("Ingresar");

    public LoginView() {
        super(Estilo.EMPRESA + " - Login");

        JPanel fondo = new JPanel(new GridBagLayout());
        fondo.setBackground(Estilo.AZUL);

        JPanel columna = new JPanel();
        columna.setOpaque(false);
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));

        JComponent logo = Estilo.logo(true, 44);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        Redondeado tarjeta = new Redondeado(Color.WHITE, 24);
        tarjeta.setLayout(new GridBagLayout());
        tarjeta.setBorder(Estilo.margen(24, 28, 24, 28));
        tarjeta.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.setMaximumSize(new Dimension(360, 330));
        tarjeta.setPreferredSize(new Dimension(360, 330));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(2, 0, 2, 0);
        JLabel t = new JLabel("Bienvenido");
        t.setFont(Estilo.TITULO);
        t.setForeground(Estilo.AZUL);
        JLabel sub = new JLabel("Ingresa para gestionar tus clientes");
        sub.setFont(Estilo.TEXTO);
        sub.setForeground(new Color(0x607D8B));
        c.gridy = 0; tarjeta.add(t, c);
        c.gridy = 1; c.insets = new Insets(0, 0, 14, 0); tarjeta.add(sub, c);
        c.insets = new Insets(2, 0, 2, 0);
        c.gridy = 2; tarjeta.add(Estilo.etiqueta("Usuario"), c);
        Estilo.estilizarCampo(txtUsuario);
        c.gridy = 3; tarjeta.add(txtUsuario, c);
        c.gridy = 4; c.insets = new Insets(10, 0, 2, 0); tarjeta.add(Estilo.etiqueta("Contraseña"), c);
        Estilo.estilizarCampo(txtClave);
        c.gridy = 5; c.insets = new Insets(2, 0, 2, 0); tarjeta.add(txtClave, c);
        c.gridy = 6; c.insets = new Insets(18, 0, 0, 0); tarjeta.add(btnIngresar, c);

        JLabel lema = new JLabel(Estilo.LEMA);
        lema.setForeground(Estilo.MENTA);
        lema.setFont(Estilo.NEGRITA);
        lema.setAlignmentX(Component.CENTER_ALIGNMENT);

        columna.add(logo);
        columna.add(Box.createVerticalStrut(14));
        columna.add(tarjeta);
        columna.add(Box.createVerticalStrut(14));
        columna.add(lema);
        fondo.add(columna);

        setContentPane(fondo);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(btnIngresar);
    }

    public String getUsuario() { return txtUsuario.getText().trim(); }
    public String getClave() { return new String(txtClave.getPassword()); }
    public JButton getBtnIngresar() { return btnIngresar; }
    public void limpiar() { txtUsuario.setText(""); txtClave.setText(""); }
}
