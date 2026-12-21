package ns.dam.p2e8dmv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanelAnimacionTest {

    private static final double ERROR = 0.000001;

    @Test
    void avanzarMueveLasBolas() {
        Edt.run(() -> {
            Bola primera = new Bola(30, 40, 5, 3, 2);
            Bola segunda = new Bola(80, 70, 5, -2, 1);
            PanelAnimacion panel = new PanelAnimacion(primera, segunda);

            // Act: damos un paso directamente sin esperar al Timer.
            panel.avanzar(100, 100);

            // Assert: cada posición cambia según su velocidad.
            assertAll(
                    () -> assertEquals(33, primera.x, ERROR),
                    () -> assertEquals(42, primera.y, ERROR),
                    () -> assertEquals(78, segunda.x, ERROR),
                    () -> assertEquals(71, segunda.y, ERROR)
            );
        });
    }

    @Test
    void rebotaEnLosBordes() {
        Edt.run(() -> {
            Bola bola = new Bola(11, 89, 10, -3, 4);
            bola.avanzar(100, 100);

            // La bola queda dentro y cambia el sentido en ambos ejes.
            assertAll(
                    () -> assertEquals(10, bola.x, ERROR),
                    () -> assertEquals(90, bola.y, ERROR),
                    () -> assertEquals(3, bola.vx, ERROR),
                    () -> assertEquals(-4, bola.vy, ERROR)
            );
        });
    }

    @Test
    void detectaContactoYDistancia() {
        Bola primera = new Bola(20, 20, 10, 0, 0);
        Bola segunda = new Bola(41, 20, 10, 0, 0);

        // A 21 píxeles no se tocan. A 20 sí.
        assertFalse(PanelAnimacion.colisionan(primera, segunda));
        segunda.x = 40;
        assertTrue(PanelAnimacion.colisionan(primera, segunda));
    }

    @Test
    void choqueIntercambiaVelocidades() {
        Edt.run(() -> {
            Bola primera = new Bola(39, 50, 10, 2, 0);
            Bola segunda = new Bola(61, 50, 10, -2, 0);
            PanelAnimacion panel = new PanelAnimacion(primera, segunda);

            panel.avanzar(100, 100);

            // Tras el choque se alejan y ya no se solapan.
            assertEquals(-2, primera.vx, ERROR);
            assertEquals(2, segunda.vx, ERROR);
            assertEquals(20, segunda.x - primera.x, ERROR);
        });
    }

    @Test
    void bolasQueSeAlejanNoInviertenLaVelocidad() {
        Edt.run(() -> {
            Bola primera = new Bola(40, 50, 10, -1, 0);
            Bola segunda = new Bola(60, 50, 10, 1, 0);
            PanelAnimacion panel = new PanelAnimacion(primera, segunda);

            // Ya se mueven en sentidos opuestos y se están separando.
            panel.avanzar(100, 100);
            assertEquals(-1, primera.vx, ERROR);
            assertEquals(1, segunda.vx, ERROR);
        });
    }

    @Test
    void temporizadorSePuedeDetener() {
        Edt.run(() -> {
            PanelAnimacion panel = new PanelAnimacion();
            try {
                panel.iniciar();
                assertTrue(panel.temporizador.isRunning());
            } finally {
                // Siempre detenemos el Timer para no dejarlo activo tras la prueba.
                panel.detener();
            }
            assertFalse(panel.temporizador.isRunning());
        });
    }
}
