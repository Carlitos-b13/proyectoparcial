package proyectoprimerparcial;

import javax.swing.*;
import java.awt.*;

public class ProyectoPrimerParcial extends JPanel {

    // -------- CLASE CAJA --------
    class Caja {
        private int x, y, w, h;
        private Color color;

        public Caja(int x, int y, int w, int h, Color color) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.color = color;
        }

        protected int getX() {
            return x;
        }

        protected int getY() {
            return y;
        }

        protected int getW() {
            return w;
        }

        protected int getH() {
            return h;
        }

        protected Color getColor() {
            return color;
        }

        public void dibujar(Graphics g) {
            g.setColor(color);
            g.fillRect(x, y, w, h);
        }
    }

    // -------- CLASE CIRCULO 
    class Circulo extends Caja {

        public Circulo(int x, int y, int r, Color color) {
            super(x, y, r, r, color);
        }

        @Override
        public void dibujar(Graphics g) {
            g.setColor(getColor());
            g.fillOval(getX(), getY(), getW(), getH());
        }
    }

    public ProyectoPrimerParcial() {
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // -------- PAISAJE --------
        Caja cielo = new Caja(0, 0, 800, 300, new Color(135, 206, 235));
        Caja pasto = new Caja(0, 300, 800, 150, new Color(60, 180, 75));
        Caja camino = new Caja(0, 350, 800, 100, new Color(90, 90, 90));

        cielo.dibujar(g);
        pasto.dibujar(g);
        camino.dibujar(g);

        // -------- SOL --------
        Circulo sol = new Circulo(600, 40, 80, Color.YELLOW);
        sol.dibujar(g);

        // -------- CARRO --------
        Caja cuerpoAbajo = new Caja(200, 290, 250, 60, Color.RED);
        Caja cuerpoArriba = new Caja(260, 240, 130, 50, Color.RED);

        Caja ventana1 = new Caja(280, 250, 40, 30, new Color(180, 220, 255));
        Caja ventana2 = new Caja(330, 250, 40, 30, new Color(180, 220, 255));

        cuerpoAbajo.dibujar(g);
        cuerpoArriba.dibujar(g);
        ventana1.dibujar(g);
        ventana2.dibujar(g);

        // -------- RUEDAS --------
        Circulo rueda1 = new Circulo(230, 330, 40, Color.BLACK);
        Circulo rueda2 = new Circulo(380, 330, 40, Color.BLACK);

        Circulo centro1 = new Circulo(242, 342, 16, Color.LIGHT_GRAY);
        Circulo centro2 = new Circulo(392, 342, 16, Color.LIGHT_GRAY);

        rueda1.dibujar(g);
        rueda2.dibujar(g);
        centro1.dibujar(g);
        centro2.dibujar(g);
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Proyecto Primer Parcial");
        ventana.setSize(800, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.add(new ProyectoPrimerParcial());
        ventana.setVisible(true);
    }
}

