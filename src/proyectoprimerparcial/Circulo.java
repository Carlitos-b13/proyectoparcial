import processing.core.PApplet;

public class Circulo {
    int x, y, diametro;
    int color;

    public Circulo(int x, int y, int diametro, int color) {
        this.x = x;
        this.y = y;
        this.diametro = diametro;
        this.color = color;
    }

    public void dibujar(PApplet p) {
        p.fill(color);
        p.ellipse(x, y, diametro, diametro);
    }
}
