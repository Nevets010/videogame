package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;

public class Enemigo {

    private int x;
    private int y;
    private int tipo;
    private int velocidad;
    private int ancho;
    private int alto;
    private String direccion = "abajo";
    private int frameActual = 0;
    private double ultimoCambioFrame = 0;

    public Enemigo(int x, int y) {
        this(x, y, 1);
    }

    public Enemigo(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;

        if (tipo == 2) {
            velocidad = 3;
            ancho = 38;
            alto = 65;
        } else if (tipo == 3) {
            velocidad = 1;
            ancho = 45;
            alto = 90;
        } else {
            this.tipo = 1;
            velocidad = 2;
            ancho = 45;
            alto = 90;
        }
    }

    public void pintar(GraphicsContext graficos) {
        String nombre = tipo == 1 ? "zombie" : tipo == 2 ? "perro" : "monja";
        Image imagen = App.imagenes.get(nombre + "_" + direccion + "_" + frameActual);

        if (imagen != null) {
            graficos.drawImage(imagen, x, y, ancho, alto);
        }
    }

    public void actualizarAnimacion(double tiempo) {
        if (tiempo - ultimoCambioFrame >= 0.14) {
            frameActual = (frameActual + 1) % 4;
            ultimoCambioFrame = tiempo;
        }
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getTipo() {
        return tipo;
    }

    public void perseguir(int jugadorX, int jugadorY) {
        int diferenciaX = jugadorX - x;
        int diferenciaY = jugadorY - y;

        if (Math.abs(diferenciaX) >= Math.abs(diferenciaY)) {
            if (diferenciaX < 0) {
                direccion = "izquierda";
            } else if (diferenciaX > 0) {
                direccion = "derecha";
            }
        } else {
            if (diferenciaY < 0) {
                direccion = "arriba";
            } else if (diferenciaY > 0) {
                direccion = "abajo";
            }
        }

        for (int i = 0; i < velocidad; i++) {
            if (diferenciaX != 0) {
                int movimientoX = diferenciaX > 0 ? 1 : -1;
                moverHorizontal(movimientoX);
                diferenciaX = jugadorX - x;
            }

            if (diferenciaY != 0) {
                int movimientoY = diferenciaY > 0 ? 1 : -1;
                moverVertical(movimientoY);
                diferenciaY = jugadorY - y;
            }
        }
    }

    private void moverHorizontal(int movimiento) {
        Rectangle siguientePosicion = new Rectangle(
                x + movimiento, y, ancho, alto);

        if (!App.hayColisionConObstaculos(siguientePosicion)) {
            x += movimiento;
        }
    }

    private void moverVertical(int movimiento) {
        Rectangle siguientePosicion = new Rectangle(
                x, y + movimiento, ancho, alto);

        if (!App.hayColisionConObstaculos(siguientePosicion)) {
            y += movimiento;
        }
    }

    public void desplazar(int cantidad) {
        y += cantidad;
    }
}
