package ns.dam.p2e8dmv;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Punto de entrada para mostrar la animación. */
public class P2E8DMV {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PanelAnimacion panel = new PanelAnimacion();
            JFrame ventana = new JFrame("Animación y colisiones");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setContentPane(panel);

            ventana.addWindowListener(new WindowAdapter() {
                @Override
                public void windowOpened(WindowEvent evento) {
                    panel.iniciar();
                }

                @Override
                public void windowClosing(WindowEvent evento) {
                    // Detenemos el Timer al cerrar la ventana.
                    panel.detener();
                }

                @Override
                public void windowClosed(WindowEvent evento) {
                    panel.detener();
                }
            });
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
