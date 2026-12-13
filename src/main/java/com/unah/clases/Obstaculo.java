package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class Obstaculo {

    private int x;
    private int y;
    private int ancho;
    private int alto;
    private String tipo;

    public Obstaculo(int x, int y, int ancho, int alto, String tipo) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.tipo = tipo;
    }

    public void pintar(GraphicsContext graficos) {
        Image imagen = App.imagenes.get(tipo);

        if (imagen == null) {
            return;
        }

        if (tipo.equals("arbol")) {
            graficos.drawImage(imagen, x - 35, y - 65, 135, 160);
        } else if (tipo.equals("arbusto")) {
            graficos.drawImage(imagen, x - 12, y - 25, 90, 82);
        }
    }

    public Rectangle obtenerRectangulo() {
        if (tipo.equals("arbol")) {
            return new Rectangle(x + 12, y + 35, 40, 40);
        }

        if (tipo.equals("arbusto")) {
            return new Rectangle(x + 5, y + 25, 55, 30);
        }

        return new Rectangle(x, y, ancho, alto);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setY(int y) {
        this.y = y;
    }
}
