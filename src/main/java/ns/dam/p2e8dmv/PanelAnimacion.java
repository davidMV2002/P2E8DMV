package ns.dam.p2e8dmv;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.Timer;

/** Panel que anima dos bolas y resuelve sus colisiones. */
public class PanelAnimacion extends JPanel {

    final Bola primera;
    final Bola segunda;
    final Timer temporizador;

    public PanelAnimacion() {
        this(new Bola(90, 90, 20, 3, 2), new Bola(360, 180, 25, -2.5, -1.5));
    }

    PanelAnimacion(Bola primera, Bola segunda) {
        this.primera = primera;
        this.segunda = segunda;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(520, 300));

        // Cada 16 ms damos un paso y pedimos a Swing que repinte.
        temporizador = new Timer(16, evento -> avanzar(getWidth(), getHeight()));
    }

    public void iniciar() {
        temporizador.start();
    }

    public void detener() {
        temporizador.stop();
    }

    public void avanzar(int ancho, int alto) {
        if (ancho <= 0 || alto <= 0) {
            return;
        }
        // Este método se puede probar directamente sin esperar al temporizador.
        primera.avanzar(ancho, alto);
        segunda.avanzar(ancho, alto);
        if (colisionan(primera, segunda)) {
            resolverColision(primera, segunda);
            primera.ajustarLimites(ancho, alto);
            segunda.ajustarLimites(ancho, alto);
        }
        repaint();
    }

    public static boolean colisionan(Bola a, Bola b) {
        // Dos círculos se tocan si la distancia entre centros no supera sus radios sumados.
        return Math.hypot(b.x - a.x, b.y - a.y) <= a.radio + b.radio;
    }

    private void resolverColision(Bola a, Bola b) {
        double dx = b.x - a.x;
        double dy = b.y - a.y;
        double distancia = Math.hypot(dx, dy);
        // La dirección entre centros permite resolver también choques diagonales.
        double nx = distancia == 0 ? 1 : dx / distancia;
        double ny = distancia == 0 ? 0 : dy / distancia;

        // Para bolas de igual masa, intercambiamos la velocidad en la dirección del choque.
        double velocidadRelativa = (b.vx - a.vx) * nx + (b.vy - a.vy) * ny;
        if (velocidadRelativa < 0) {
            a.vx += velocidadRelativa * nx;
            a.vy += velocidadRelativa * ny;
            b.vx -= velocidadRelativa * nx;
            b.vy -= velocidadRelativa * ny;
        }

        // Separamos las bolas si se han solapado para evitar que queden pegadas.
        double solapamiento = a.radio + b.radio - distancia;
        if (solapamiento > 0) {
            a.x -= nx * solapamiento / 2;
            a.y -= ny * solapamiento / 2;
            b.x += nx * solapamiento / 2;
            b.y += ny * solapamiento / 2;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D dibujo = (Graphics2D) g.create();
        try {
            dibujo.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            dibujarBola(dibujo, primera, Color.BLUE);
            dibujarBola(dibujo, segunda, Color.ORANGE);
        } finally {
            dibujo.dispose();
        }
    }

    private void dibujarBola(Graphics2D dibujo, Bola bola, Color color) {
        dibujo.setColor(color);
        int diametro = (int) Math.round(2 * bola.radio);
        dibujo.fillOval((int) Math.round(bola.x - bola.radio),
                (int) Math.round(bola.y - bola.radio), diametro, diametro);
    }
}
