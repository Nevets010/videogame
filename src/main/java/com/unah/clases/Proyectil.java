package com.unah.clases;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Proyectil {

    private int x;
    private int y;

    private int velocidad = 7;

    private int direccionX;
    private int direccionY;

    public Proyectil(int x, int y, int direccionX, int direccionY) {
        this.x = x;
        this.y = y;

        this.direccionX = direccionX;
        this.direccionY = direccionY;
    }

    public void mover() {
        x += direccionX * velocidad;
        y += direccionY * velocidad;
    }

    public void pintar(GraphicsContext graficos) {
        graficos.setFill(Color.BLUE);
        graficos.fillOval(x, y, 8, 15);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, 8, 15);
    }
}