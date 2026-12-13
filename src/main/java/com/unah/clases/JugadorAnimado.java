package com.unah.clases;

import java.util.HashMap;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class JugadorAnimado {
    private int x;
    private int y;
    private int velocidad;
    private String indiceImagen;
    private int anchoImagen;
    private int altoImagen;
	// Dimensiones del personaje en pantalla
	private final int anchoJugador = 40;
	private final int altoJugador = 80;
    private int xImagen;
    private int yImagen;
    private HashMap<String, Animacion> animaciones;
    private String animacionActual;
    private int puntuacion = 0;

    public JugadorAnimado(int x, int y, String indiceImagen, int velocidad, String animacionActual) {
        this.x = x;
        this.y = y;
        this.indiceImagen = indiceImagen;
        this.velocidad = velocidad;
        inicializarAnimaciones();
        this.animacionActual = animaciones.containsKey(animacionActual) ? animacionActual : "abajo";
        actualizarCoordenadasImagen(animaciones.get(this.animacionActual).getCoordenadasImagenes()[0]);
    }

    public void mover() {
        int movimientoX = 0;
        int movimientoY = 0;

        if (App.derecha) {
            movimientoX += velocidad;
            animacionActual = "derecha";
        }
        if (App.izquierda) {
            movimientoX -= velocidad;
            animacionActual = "izquierda";
        }
        if (App.arriba) {
            movimientoY -= velocidad;
            if (!App.derecha && !App.izquierda) animacionActual = "arriba";
        }
        if (App.abajo) {
            movimientoY += velocidad;
            if (!App.derecha && !App.izquierda) animacionActual = "abajo";
        }

        if (movimientoX != 0 && movimientoY != 0) {
            movimientoX = (int) Math.round(movimientoX / Math.sqrt(2));
            movimientoY = (int) Math.round(movimientoY / Math.sqrt(2));
        }

        Rectangle siguienteX = new Rectangle(
            x + movimientoX,
            y,
            anchoJugador,
            altoJugador
        );

        if (movimientoX != 0 && !App.hayColisionConObstaculos(siguienteX)) {
            x += movimientoX;
        }

        Rectangle siguienteY = new Rectangle(
            x,
            y + movimientoY,
            anchoJugador,
            altoJugador
        );

        if (movimientoY != 0 && !App.hayColisionConObstaculos(siguienteY)) {
            y += movimientoY;
        }

        if (x > 1000 - anchoJugador) x = 1000 - anchoJugador;
        if (x < 0) x = 0;
        if (y < 300) y = 300;
        if (y > 500 - altoJugador) y = 500 - altoJugador;
    }

    public void actualizarAnimacion(double t) {
        Animacion animacion = animaciones.get(animacionActual);
        if (animacion == null) return;
        Rectangle frame = animacion.calcularFrame(t);
        if (frame != null) actualizarCoordenadasImagen(frame);
    }

    private void actualizarCoordenadasImagen(Rectangle frame) {
        xImagen = (int) frame.getX();
        yImagen = (int) frame.getY();
        anchoImagen = (int) frame.getWidth();
        altoImagen = (int) frame.getHeight();
    }

    public void pintar(GraphicsContext graficos) {

    int anchoDibujo = anchoJugador;
    int altoDibujo = altoJugador;

    // Las animaciones laterales necesitan más anchura.
    if (animacionActual.equals("izquierda") ||
        animacionActual.equals("derecha")) {

        anchoDibujo = 62;
    }

    // Mantener el personaje centrado en su posición.
    int posicionX = x - (anchoDibujo - anchoJugador) / 2;

    graficos.drawImage(
        App.imagenes.get(this.indiceImagen),
        this.xImagen,
        this.yImagen,
        this.anchoImagen,
        this.altoImagen,
        posicionX,
        this.y,
        anchoDibujo,
        altoDibujo
    );

    graficos.fillText("Puntuacion " + puntuacion, 0, 400);
}

    public Rectangle obtenerRectangulo() {
    return new Rectangle(
        this.x,
        this.y,
        anchoJugador,
        altoJugador
    );
}

    public void inicializarAnimaciones() {
        animaciones = new HashMap<String, Animacion>();

        // Fila 1: mirando hacia abajo.
        Rectangle[] abajo = {
            new Rectangle(287, 27, 111, 219), new Rectangle(569, 27, 111, 219),
            new Rectangle(853, 27, 113, 219), new Rectangle(1136, 26, 113, 219)
        };
        // Fila 2: mirando hacia arriba.
        Rectangle[] arriba = {
            new Rectangle(568, 273, 112, 215), new Rectangle(856, 272, 111, 216),
            new Rectangle(1139, 272, 112, 220), new Rectangle(287, 271, 111, 221)
        };
        // Fila 3: mirando hacia la izquierda.
        Rectangle[] izquierda = {
            new Rectangle(247, 523, 170, 212), new Rectangle(526, 522, 153, 213),
            new Rectangle(811, 522, 157, 213), new Rectangle(1091, 521, 170, 213)
        };
        // Fila 4: mirando hacia la derecha.
        Rectangle[] derecha = {
            new Rectangle(259, 770, 171, 217), new Rectangle(547, 770, 163, 217),
            new Rectangle(840, 770, 157, 211), new Rectangle(1114, 771, 172, 220)
        };

        animaciones.put("abajo", new Animacion("abajo", abajo, 0.15));
        animaciones.put("arriba", new Animacion("arriba", arriba, 0.15));
        animaciones.put("izquierda", new Animacion("izquierda", izquierda, 0.15));
        animaciones.put("derecha", new Animacion("derecha", derecha, 0.15));
    }

    public void verificarColisiones(Item item) {
        if (item == null || item.isCapturado()) return;
        if (obtenerRectangulo().intersects(item.obtenerRectangulo().getBoundsInLocal())) {
            System.out.println("Estan colisionando");
            puntuacion++;
            item.setCapturado(true);
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}
