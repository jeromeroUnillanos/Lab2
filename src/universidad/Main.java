package universidad;

import javax.swing.SwingUtilities;
import universidad.ui.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        // Asegura que H2Database se cargue y ejecute su bloque estático
        try {
            Class.forName("universidad.H2Database");
            System.out.println("Base de datos inicializada correctamente.");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Luego abre la ventana
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
