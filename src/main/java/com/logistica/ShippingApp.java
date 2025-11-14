package com.logistica;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ShippingApp extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(ShippingApp.class.getName());
    private JTextField txtNombre;
    private JTextField txtEmail;
    private JTextField txtPeso;
    private JTextField txtDestino;
    private JCheckBox chkInternacional;
    private JCheckBox chkPeligroso;
    private JTextArea txtResultado;
    private JButton btnProcesar;

    private final ShippingFacade shippingFacade;

    public ShippingApp() {
        super("Sistema de Envío de Paquetes");
        this.shippingFacade = new ShippingFacade();
        initComponents();
    }

    private void initComponents() {
        // Main layout
        setLayout(new BorderLayout(10, 10));

        // ===== Top panel: form =====
        JPanel panelFormulario = new JPanel(new GridLayout(0, 2, 5, 5));

        panelFormulario.add(new JLabel("Nombre del cliente:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Correo electrónico:"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        panelFormulario.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        panelFormulario.add(txtPeso);

        panelFormulario.add(new JLabel("Destino (ciudad/país):"));
        txtDestino = new JTextField();
        panelFormulario.add(txtDestino);

        panelFormulario.add(new JLabel("¿Envío internacional?"));
        chkInternacional = new JCheckBox();
        panelFormulario.add(chkInternacional);

        panelFormulario.add(new JLabel("¿Material peligroso?"));
        chkPeligroso = new JCheckBox();
        panelFormulario.add(chkPeligroso);

        add(panelFormulario, BorderLayout.NORTH);

        // ===== Center panel: result area =====
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado del proceso"));
        add(scroll, BorderLayout.CENTER);

        // ===== Bottom panel: button =====
        JPanel panelBoton = new JPanel();
        btnProcesar = new JButton("Procesar envío");
        panelBoton.add(btnProcesar);
        add(panelBoton, BorderLayout.SOUTH);

        // Button action
        btnProcesar.addActionListener(e -> procesarEnvio());

        // Window settings
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null); // center on screen
    }

    private void procesarEnvio() {
        try {
            // Read data from UI
            String nombre = txtNombre.getText().trim();
            String email = txtEmail.getText().trim();
            String pesoStr = txtPeso.getText().trim();
            String destino = txtDestino.getText().trim();
            boolean internacional = chkInternacional.isSelected();
            boolean peligroso = chkPeligroso.isSelected();

            if (nombre.isEmpty() || email.isEmpty() || pesoStr.isEmpty() || destino.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Todos los campos son obligatorios.",
                        "Error de validación",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double peso;
            try {
                peso = Double.parseDouble(pesoStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El peso debe ser un número válido.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create model objects
            Cliente cliente = new Cliente(nombre, email);
            Paquete paquete = new Paquete(peso, destino, internacional, peligroso);

            // Use the Facade
            ShippingResult result = shippingFacade.procesarEnvio(cliente, paquete);

            // Show result in the text area
            StringBuilder sb = new StringBuilder();
            sb.append("ENVÍO PROCESADO CORRECTAMENTE\n");
            sb.append("-----------------------------\n");
            sb.append("Cliente: ").append(cliente.getNombre()).append("\n");
            sb.append("Tracking: ").append(result.getTracking()).append("\n");
            sb.append("Bodega asignada: ").append(result.getBodegaAsignada()).append("\n");
            sb.append("Costo total: $").append(String.format("%.2f", result.getCosto())).append("\n\n");
            sb.append("Detalle:\n");
            sb.append(result.getDetalle());

            txtResultado.setText(sb.toString());

        } catch (BusinessException ex) {
            LOGGER.log(Level.WARNING, "Error de negocio al procesar el envío.", ex);
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error de negocio",
                    JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            LOGGER.log(Level.SEVERE, "Ocurrió un error inesperado.", ex);
            JOptionPane.showMessageDialog(this,
                    "Ocurrió un error inesperado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main(String[] args) {
        // Launch GUI in the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new ShippingApp().setVisible(true));
    }
}