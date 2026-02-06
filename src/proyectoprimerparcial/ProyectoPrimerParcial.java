import processing.core.PApplet;

public class ProyectoPrimerParcial extends PApplet {

    Caja cielo, pasto, camino;
    Caja cuerpoAbajo, cuerpoArriba, ventana1, ventana2;
    Circulo sol, rueda1, rueda2, centro1, centro2;

    public void settings() {
        size(800, 500);
    }

    public void setup() {
        
        cielo = new Caja(0, 0, 800, 300, color(135, 206, 235));
        pasto = new Caja(0, 300, 800, 100, color(60, 180, 75));
        camino = new Caja(0, 400, 800, 100, color(90, 90, 90));

        
        sol = new Circulo(650, 80, 80, color(255, 255, 0));

        
        cuerpoAbajo = new Caja(200, 320, 300, 60, color(255, 0, 0));
        cuerpoArriba = new Caja(270, 270, 160, 50, color(255, 0, 0));

       
        ventana1 = new Caja(290, 280, 50, 30, color(180, 220, 255));
        ventana2 = new Caja(350, 280, 50, 30, color(180, 220, 255));

        
        rueda1 = new Circulo(270, 380, 50, color(0));
        rueda2 = new Circulo(430, 380, 50, color(0));

        
        centro1 = new Circulo(270, 380, 18, color(200));
        centro2 = new Circulo(430, 380, 18, color(200));
    }

    public void draw() {
        background(255);

        cielo.dibujar(this);
        pasto.dibujar(this);
        camino.dibujar(this);

        sol.dibujar(this);

        cuerpoAbajo.dibujar(this);
        cuerpoArriba.dibujar(this);
        ventana1.dibujar(this);
        ventana2.dibujar(this);

        rueda1.dibujar(this);
        rueda2.dibujar(this);
        centro1.dibujar(this);
        centro2.dibujar(this);
    }

    public static void main(String[] args) {
        PApplet.main("ProyectoPrimerParcial");
    }
}
