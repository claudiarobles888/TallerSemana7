package avengers;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Inventario inventario = new Inventario();
            Servicio servicio = new Servicio(inventario);
            
            Ventana v = new Ventana(servicio);

            JFrame frame = new JFrame("Misiones Vengadores");
            frame.setContentPane(v.getPanelPrincipal());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.pack();
            frame.setVisible(true);
        });
    }
}