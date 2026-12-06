package semana17.swing;
import java.awt.*;
import javax.swing.*;
public class VentanaFluida extends JFrame {
    private final JButton btnReporte = new JButton("Generar reporte");
    private final JLabel lblEstado = new JLabel("Esperando...", JLabel.CENTER);
    private final JProgressBar barra = new JProgressBar(0, 10);
    public VentanaFluida() {
        super("Reporte - version con hilo");
        setLayout(new GridLayout(3, 1, 8, 8));
        barra.setStringPainted(true);
        barra.setForeground(new Color(0x1E7A46));
        add(btnReporte); add(barra); add(lblEstado);
        btnReporte.addActionListener(e -> generar());
        setSize(380, 170); setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    private void generar() {
        btnReporte.setEnabled(false); barra.setValue(0);
        lblEstado.setText("Procesando...");
        new Thread(() -> {
            try {
                for (int paso = 1; paso <= 10; paso++) {
                    Thread.sleep(300);
                    int avance = paso;
                    SwingUtilities.invokeLater(() -> barra.setValue(avance));
                }
                SwingUtilities.invokeLater(() -> lblEstado.setText("Reporte listo"));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                SwingUtilities.invokeLater(() -> lblEstado.setText("Interrumpido"));
            } finally {
                SwingUtilities.invokeLater(() -> btnReporte.setEnabled(true));
            }
        }).start();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaFluida().setVisible(true));
    }
}
