package vista;

import datos.ConexionBD;
import descuentos.ReglaPorMonto;
import descuentos.ServicioDescuento;

import javax.swing.*;
import java.awt.*;

/** Vista (Swing): solo gestiona la interfaz y delega la lógica en ServicioDescuento. */
public class VentanaPrincipal extends JFrame {
    final JTextField txtMonto = new JTextField(10);
    final JButton btnCalcular = new JButton("Calcular Descuento");
    final JTextArea txtResultado = new JTextArea(10, 40);
    private final ServicioDescuento servicio;

    public VentanaPrincipal(ServicioDescuento servicio) {
        super("Cafetería - Descuentos");
        this.servicio = servicio;
        construirInterfaz();
        mostrarEstadoConexion();
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel entrada = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        entrada.add(new JLabel("Monto total ($):"));
        entrada.add(txtMonto);
        entrada.add(btnCalcular);

        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        panel.add(entrada, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        setContentPane(panel);

        // Evento: 1) obtener monto, 2) aplicar lógica lambda, 3) mostrar resultado
        btnCalcular.addActionListener(e -> calcular());
        txtMonto.addActionListener(e -> calcular());

        pack();
        setLocationRelativeTo(null);
    }

    private void mostrarEstadoConexion() {
        txtResultado.setText(new ConexionBD().probarConexion() + "\n");
    }

    void calcular() {
        try {
            double total = Double.parseDouble(txtMonto.getText().trim().replace(',', '.'));
            double finalConDescuento = servicio.calcularTotalFinal(total);
            txtResultado.append(String.format(
                    "%nTotal: $%.2f%nDescuento: $%.2f%nTotal final: $%.2f%n",
                    total, total - finalConDescuento, finalConDescuento));
        } catch (NumberFormatException ex) {
            txtResultado.append("\nERROR: ingrese un monto numérico válido.\n");
        } catch (IllegalArgumentException ex) {
            txtResultado.append("\nERROR: " + ex.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        ServicioDescuento servicio = new ServicioDescuento();
        servicio.agregarRegla(new ReglaPorMonto());
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(servicio).setVisible(true));
    }
}
