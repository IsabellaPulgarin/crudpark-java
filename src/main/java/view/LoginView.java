package view;

import javax.swing.*;
import java.awt.*;
import controller.OperatorController;
import model.Operador;

public class LoginView extends JFrame {
    private final OperatorController operatorController = new OperatorController();

    public LoginView() {
        setTitle("Login - CrudPark");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null); // centra la ventana en pantalla

        // --- Panel principal ---
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;

        JLabel title = new JLabel("🔒 Iniciar Sesión");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        mainPanel.add(new JLabel("Usuario:"), gbc);

        JTextField user = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(user, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("Contraseña:"), gbc);

        JPasswordField pass = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(pass, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton btn = new JButton("Login");
        btn.setPreferredSize(new Dimension(100, 30));
        mainPanel.add(btn, gbc);

        add(mainPanel);

        // --- Acción del botón ---
        btn.addActionListener(e -> {
            String usuario = user.getText().trim();
            String password = new String(pass.getPassword());

            if (usuario.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese usuario");
                return;
            }

            Operador op = operatorController.findByUsuario(usuario);
            if (op == null || !op.isActivo()) {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado o inactivo");
                return;
            }

            if (!password.equals(op.getPasswordHash())) {
                JOptionPane.showMessageDialog(this, "Credenciales inválidas");
                return;
            }

            new MainView(op).setVisible(true);
            this.dispose();
        });
    }

}
