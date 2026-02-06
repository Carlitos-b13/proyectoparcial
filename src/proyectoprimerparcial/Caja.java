import processing.core.PApplet;

public class Caja {
    int x, y, ancho, alto;
    int color;

    public Caja(int x, int y, int ancho, int alto, int color) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.color = color;
    }

    public void dibujar(PApplet p) {
        p.fill(color);
        p.rect(x, y, ancho, alto);
    }
}
