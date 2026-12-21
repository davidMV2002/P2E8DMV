package ns.dam.p2e8dmv;

/** Bola con posición, radio y velocidad en píxeles por paso. */
public class Bola {

    double x;
    double y;
    double vx;
    double vy;
    final double radio;

    public Bola(double x, double y, double radio, double vx, double vy) {
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser positivo.");
        }
        this.x = x;
        this.y = y;
        this.radio = radio;
        this.vx = vx;
        this.vy = vy;
    }

    public void avanzar(int ancho, int alto) {
        // Un paso mueve la bola según su velocidad.
        x += vx;
        y += vy;
        ajustarLimites(ancho, alto);
    }

    void ajustarLimites(int ancho, int alto) {
        // Si toca una pared, la colocamos dentro y cambiamos el sentido.
        if (ancho < 2 * radio) {
            x = ancho / 2.0;
        } else if (x <= radio) {
            x = radio;
            if (vx < 0) vx = -vx;
        } else if (x >= ancho - radio) {
            x = ancho - radio;
            if (vx > 0) vx = -vx;
        }
        if (alto < 2 * radio) {
            y = alto / 2.0;
        } else if (y <= radio) {
            y = radio;
            if (vy < 0) vy = -vy;
        } else if (y >= alto - radio) {
            y = alto - radio;
            if (vy > 0) vy = -vy;
        }
    }
}
