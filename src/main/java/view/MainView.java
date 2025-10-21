package view;

import javax.swing.*;
import javax.swing.border.*;
import controller.TicketController;
import model.Operador;
import model.Pago;
import service.TicketService;
import model.Ticket;
import java.awt.*;

public class MainView extends JFrame {
    private final TicketController ticketController;
    private final Operador usuarioOperador;
    private JTextField placaField;

    public MainView(Operador usuarioOperador) {
        this.usuarioOperador = usuarioOperador;
        this.ticketController = new TicketController(new TicketService());
        initUI();
    }

    private void initUI() {
        setTitle("🚗 CrudPark - Operador: " + usuarioOperador.getNombre());
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🎨 Colores base
        Color bgColor = new Color(240, 243, 248);
        Color cardColor = Color.WHITE;
        Color accent = new Color(66, 133, 244); // azul Google
        Color success = new Color(52, 168, 83); // verde
        Color danger = new Color(234, 67, 53); // rojo

        // Fondo principal
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(bgColor);

        // Tarjeta central
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(cardColor);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 225, 230), 1, true),
                new EmptyBorder(25, 25, 25, 25)
        ));
        card.setPreferredSize(new Dimension(420, 300));

        // Encabezado
        JLabel title = new JLabel("🅿️ Sistema de Parqueadero", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(accent);

        JLabel subtitle = new JLabel("Operador: " + usuarioOperador.getNombre(), SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(90, 90, 90));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(cardColor);
        header.add(title);
        header.add(subtitle);
        card.add(header, BorderLayout.NORTH);

        // Formulario centrado
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(cardColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lblPlaca = new JLabel("Ingrese la placa:");
        lblPlaca.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblPlaca.setForeground(new Color(50, 50, 50));

        placaField = new JTextField(12);
        placaField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        placaField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(5, 8, 5, 8)
        ));

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lblPlaca, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(placaField, gbc);

        card.add(formPanel, BorderLayout.CENTER);

        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(cardColor);

        JButton btnGenerar = createStyledButton("🧾 Generar Ticket", success);
        JButton btnCerrar = createStyledButton("💰 Cerrar Ticket", danger);

        buttonPanel.add(btnGenerar);
        buttonPanel.add(btnCerrar);

        card.add(buttonPanel, BorderLayout.SOUTH);

        // Agregar la tarjeta al centro del fondo
        background.add(card);
        add(background);

        // Acciones
        btnGenerar.addActionListener(e -> generarTicket());
        btnCerrar.addActionListener(e -> cerrarTicket());
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(0, 0, 0, 30), 1, true),
                new EmptyBorder(10, 20, 10, 20)
        ));
        return btn;
    }

    private void generarTicket() {
        String placa = placaField.getText().trim().toUpperCase();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una placa válida");
            return;
        }
        try {
            Ticket t = ticketController.createTicket(placa, usuarioOperador);
            JOptionPane.showMessageDialog(this, "✅ Ticket creado con ID: " + t.getId());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear ticket: " + ex.getMessage());
        }
    }

    private void cerrarTicket() {
        String placa = placaField.getText().trim().toUpperCase();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una placa válida");
            return;
        }

        String[] metodoPago = {"Efectivo", "Tarjeta", "Transferencia"};
        String metodoSeleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el método de pago:",
                "Métodos de Pago",
                JOptionPane.QUESTION_MESSAGE,
                null,
                metodoPago,
                metodoPago[0]
        );

        if (metodoSeleccionado == null) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar un método de pago.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Ticket t = ticketController.closeTicket(placa, usuarioOperador);
            Pago p = ticketController.metodoPago(metodoSeleccionado, t, usuarioOperador);

            int minutes = p.getTiempoEstadiaMinutos();
            long hours = minutes / 60;
            long remaining = minutes % 60;
            String durationText = (hours > 0)
                ? String.format("%dh %02dmin", hours, remaining)
                : remaining + " min";

            JOptionPane.showMessageDialog(this,
                    "🅿️ Ticket cerrado.\n\n" +
                            "ID: " + t.getId() +
                            "\nPlaca: " + t.getPlaca() +
                            "\nTipo: " + t.getTipoVehiculo() +
                            "\nTiempo de estadía: " + durationText +
                            "\nMétodo: " + p.getMetodoPago() +
                            "\nMonto total: " + t.getTotal());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cerrar ticket: " + ex.getMessage());
        }
    }
}
