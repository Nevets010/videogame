package com.unah;

import java.util.ArrayList;
import java.util.HashMap;

import com.unah.clases.Item;
import com.unah.clases.Enemigo;
import com.unah.clases.JugadorAnimado;
import com.unah.clases.Obstaculo;
import com.unah.clases.Proyectil;
import com.unah.clases.Tile;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {

    private Scene escena;
    private Group root;
    private Canvas canvas;
    private GraphicsContext graficos;
    private int puntuacion = 0;
    private int vidas = 3;
    private Image spriteVidas;
    private Image spritePuntuacion;
    //private Jugador jugador;
    private JugadorAnimado jugadorAnimado;

    public static boolean derecha = false;
    public static boolean izquierda = false;
    public static boolean arriba = false;
    public static boolean abajo = false;

    public static HashMap<String, Image> imagenes; //Shift+Ctrl+O

    private Item item;
    private Item item2;
    //private ArrayList<Image> imagenes;
    private ArrayList<Tile> tiles;
    private double desplazamientoFondo = 0;
    private int distanciaScroll = 0;
    private int distanciaRecorrida = 0;
    private int siguienteEncuentro = 0;
    private int proximaDistanciaEncuentro = 400;
    private int patronBosque = 0;
    private ArrayList<Proyectil> disparos;
    private ArrayList<Enemigo> enemigos;
    public static ArrayList<Obstaculo> obstaculos;

    private int[][] mapa = {
        {6,0,0,0,0,0,0},
        {4,0,0,0,0,0,0},
        {4,0,0,0,0,0,0},
        {4,0,0,0,0,0,0},
        {4,0,0,0,0,6,0},
        {4,0,0,2,666,4,0},
        {4,0,0,0,1,4,0},
        {4,0,0,0,0,5,0},
        {4,0,0,0,0,0,0},
        {4,0,0,0,0,0,0},
        {4,0,0,0,0,0,0},
        {5,0,0,0,0,0,0}
    };

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage ventana) throws Exception {
        inicializarComponentes();
        graficos = canvas.getGraphicsContext2D();
        root.getChildren().add(canvas);
        ventana.setScene(escena);
        ventana.setTitle("Juego super genial");
        gestionarEventos();
        ventana.show();
        cicloJuego();
    }

    public void inicializarComponentes() {
        //jugador = new Jugador(-50,400,"goku",1);
        jugadorAnimado = new JugadorAnimado(467, 350, "soldado", 4, "abajo");

        root = new Group();
        escena = new Scene(root, 1000, 500);
        canvas = new Canvas(1000, 500);
        imagenes = new HashMap<String, Image>();
        disparos = new ArrayList<Proyectil>();
        enemigos = new ArrayList<Enemigo>();

        obstaculos = new ArrayList<Obstaculo>();
        obstaculos.add(new Obstaculo(100, 100, 65, 80, "arbol"));
        obstaculos.add(new Obstaculo(800, 120, 65, 80, "arbol"));
        obstaculos.add(new Obstaculo(400, 100, 65, 55, "arbusto"));
        obstaculos.add(new Obstaculo(650, 250, 65, 55, "arbusto"));

        item = new Item(100, 200, 0, 0, "item");
        item2 = new Item(200, 200, 0, 0, "item");

        cargarImagenes();
        cargarTiles();
    }

    public void cargarImagenes() {
        imagenes.put("fondo", new Image(getClass().getResourceAsStream("/com/unah/fondo_pasto.png")));
        spriteVidas = new Image(getClass().getResourceAsStream("/com/unah/vidas.png"));
        spritePuntuacion = new Image(getClass().getResourceAsStream("/com/unah/puntuacion.png"));
        imagenes.put("arbol", new Image(getClass().getResourceAsStream("/com/unah/arbol.png")));
        imagenes.put("arbusto", new Image(getClass().getResourceAsStream("/com/unah/arbusto.png")));
        cargarSpritesEnemigos("zombie");
        cargarSpritesEnemigos("perro");
        cargarSpritesEnemigos("monja");
        imagenes.put("goku", new Image(getClass().getResource("goku.png").toExternalForm()));
        imagenes.put("goku-furioso", new Image(getClass().getResource("goku-furioso.png").toExternalForm()));
        imagenes.put("tilemap", new Image(getClass().getResource("tilemap.png").toExternalForm()));
        imagenes.put("megaman", new Image(getClass().getResource("megaman.png").toExternalForm()));
        imagenes.put("soldado", new Image(getClass().getResource("soldado.png").toExternalForm()));
        imagenes.put("item", new Image(getClass().getResource("item.png").toExternalForm()));
    }

    private void cargarSpritesEnemigos(String nombre) {
        String[] direcciones = {"abajo", "arriba", "izquierda", "derecha"};

        for (String direccion : direcciones) {
            for (int frame = 0; frame < 4; frame++) {
                String clave = nombre + "_" + direccion + "_" + frame;
                String ruta = "/com/unah/enemigos/" + clave + ".png";
                imagenes.put(clave, new Image(getClass().getResourceAsStream(ruta)));
            }
        }
    }

    public void pintar() {
        graficos.drawImage(imagenes.get("fondo"), 0, desplazamientoFondo, 1000, 500);
        graficos.drawImage(imagenes.get("fondo"), 0, desplazamientoFondo - 500, 1000, 500);

        graficos.drawImage(spritePuntuacion, 10, 8, 24, 24);
        graficos.drawImage(spriteVidas, 10, 36, 24, 24);
        graficos.setFill(Color.WHITE);
        graficos.fillText(String.valueOf(puntuacion), 40, 26);
        graficos.fillText(String.valueOf(vidas), 40, 54);

        for (Obstaculo obstaculo : obstaculos) {
            obstaculo.pintar(graficos);
        }

        //jugador.pintar(graficos);
        jugadorAnimado.pintar(graficos);
        ///Pintar tiles

        for (Proyectil proyectil : disparos) {
            proyectil.pintar(graficos);
        }

        for (Enemigo enemigo : enemigos) {
            enemigo.pintar(graficos);
        }
    }

    public void cargarTiles() {
        tiles = new ArrayList<Tile>();

        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                if (mapa[i][j] != 0) {
                    tiles.add(new Tile(mapa[i][j], i * 70, j * 70, "tilemap", 0));
                }
            }
        }
    }

    public void gestionarEventos() {
        //Evento cuando se presiona una tecla
        escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent evento) {
                    //Aqui tengo que poner el codigo para identificar cuando se presiono una tecla
                switch (evento.getCode().toString()) {
                    case "D":
                        derecha = true;
                        break;
                    case "A":
                        izquierda = true;
                        break;
                    case "W":
                        arriba = true;
                        break;
                    case "S":
                        abajo = true;
                        break;
                    case "UP":
                        disparos.add(new Proyectil(
                                jugadorAnimado.getX() + 33,
                                jugadorAnimado.getY() + 20,
                                0, -1));
                        break;
                    case "DOWN":
                        disparos.add(new Proyectil(
                                jugadorAnimado.getX() + 33,
                                jugadorAnimado.getY() + 20,
                                0, 1));
                        break;
                    case "LEFT":
                        disparos.add(new Proyectil(
                                jugadorAnimado.getX() + 33,
                                jugadorAnimado.getY() + 20,
                                -1, 0));
                        break;
                    case "RIGHT":
                        disparos.add(new Proyectil(
                                jugadorAnimado.getX() + 33,
                                jugadorAnimado.getY() + 20,
                                1, 0));
                        break;
                }
            }
        });

        escena.setOnKeyReleased(new EventHandler<KeyEvent>() {
            //Aqui tengo que poner el codigo para identificar cuando se soltó una tecla
            @Override
            public void handle(KeyEvent evento) {
                switch (evento.getCode().toString()) {
                    case "D":
                        derecha = false;
                        break;
                    case "A":
                        izquierda = false;
                        break;
                    case "W":
                        arriba = false;
                        break;
                    case "S":
                        abajo = false;
                        break;
                }
            }
        });
    }

    public void cicloJuego() {
        long tiempoInicial = System.nanoTime();

        AnimationTimer animationTimer = new AnimationTimer() {
            //Esta rutina simula un ciclo de 60FPS
            @Override
            public void handle(long tiempoActualNanoSegundos) {
                double t = (tiempoActualNanoSegundos - tiempoInicial) / 1000000000.0;
                pintar();
                actualizar(t);
            }
        };

        animationTimer.start(); //Inicia el ciclo
    }

    public void actualizar(double t) {
        jugadorAnimado.mover();
        jugadorAnimado.actualizarAnimacion(t);

        if (arriba && jugadorAnimado.getY() <= 300) {
            desplazamientoFondo += 4;

            if (desplazamientoFondo >= 500) {
                desplazamientoFondo = 0;
            }

            for (Enemigo enemigo : enemigos) {
                enemigo.desplazar(4);
            }

            for (int i = obstaculos.size() - 1; i >= 0; i--) {
                Obstaculo obstaculo = obstaculos.get(i);
                obstaculo.setY(obstaculo.getY() + 4);

                if (obstaculo.getY() > 550) {
                    obstaculos.remove(i);
                }
            }

            distanciaScroll += 4;
            distanciaRecorrida += 4;
            generarEncuentros();

            if (distanciaScroll >= 200) {
                distanciaScroll = 0;
                generarSeccionBosque();
            }
        }

        for (int i = enemigos.size() - 1; i >= 0; i--) {
            Enemigo enemigo = enemigos.get(i);

            enemigo.actualizarAnimacion(t);
            enemigo.perseguir(
                    jugadorAnimado.getX(),
                    jugadorAnimado.getY()
            );

            if (enemigo.getY() > 550) {
                enemigos.remove(i);
                continue;
            }

            if (jugadorAnimado.obtenerRectangulo().intersects(
                    enemigo.obtenerRectangulo().getBoundsInLocal())) {
                vidas--;
                enemigos.remove(i);

                if (vidas <= 0) {
                    reiniciarPartida();
                    return;
                }
            }
        }

        for (int i = disparos.size() - 1; i >= 0; i--) {
            disparos.get(i).mover();

            if (disparos.get(i).getY() < 0
                    || disparos.get(i).getY() > 500
                    || disparos.get(i).getX() < 0
                    || disparos.get(i).getX() > 1000) {
                disparos.remove(i);
            }
        }

        for (int i = disparos.size() - 1; i >= 0; i--) {
            boolean disparoEliminado = false;

            for (int j = enemigos.size() - 1; j >= 0; j--) {
                if (disparos.get(i).obtenerRectangulo().intersects(
                        enemigos.get(j).obtenerRectangulo().getBoundsInLocal())) {
                    puntuacion += enemigos.get(j).getTipo() == 2 ? 2 : 1;
                    disparos.remove(i);
                    enemigos.remove(j);
                    disparoEliminado = true;
                    break;
                }
            }

            if (disparoEliminado) {
                continue;
            }
        }

        jugadorAnimado.verificarColisiones(item);
        jugadorAnimado.verificarColisiones(item2);
    }

    private void reiniciarPartida() {
        puntuacion = 0;
        vidas = 3;
        jugadorAnimado = new JugadorAnimado(467, 350, "soldado", 4, "abajo");
        disparos.clear();
        enemigos.clear();
        obstaculos.clear();
        obstaculos.add(new Obstaculo(100, 100, 65, 80, "arbol"));
        obstaculos.add(new Obstaculo(800, 120, 65, 80, "arbol"));
        obstaculos.add(new Obstaculo(400, 100, 65, 55, "arbusto"));
        obstaculos.add(new Obstaculo(650, 250, 65, 55, "arbusto"));
        item = new Item(100, 200, 0, 0, "item");
        item2 = new Item(200, 200, 0, 0, "item");
        desplazamientoFondo = 0;
        distanciaScroll = 0;
        distanciaRecorrida = 0;
        siguienteEncuentro = 0;
        proximaDistanciaEncuentro = 400;
        patronBosque = 0;
        derecha = false;
        izquierda = false;
        arriba = false;
        abajo = false;
    }

    private void generarEncuentros() {
        int[] intervalos = {
            400, 400, 400, 500, 500, 600, 700, 800, 800, 400
        };

        if (distanciaRecorrida < proximaDistanciaEncuentro) {
            return;
        }

        switch (siguienteEncuentro) {
            case 0:
                agregarEnemigo(1, 475);
                break;

            case 1:
                agregarEnemigo(1, 260);
                agregarEnemigo(1, 700);
                break;

            case 2:
                agregarEnemigo(2, 475);
                break;

            case 3:
                agregarEnemigo(1, 250);
                agregarEnemigo(2, 700);
                break;

            case 4:
                agregarEnemigo(3, 475);
                break;

            case 5:
                agregarEnemigo(2, 280);
                agregarEnemigo(3, 700);
                break;

            case 6:
                agregarEnemigo(3, 220);
                agregarEnemigo(2, 475);
                agregarEnemigo(3, 730);
                break;

            case 7:
                agregarEnemigo(2, 250);
                agregarEnemigo(3, 700);
                break;

            case 8:
                agregarEnemigo(3, 180);
                agregarEnemigo(2, 475);
                agregarEnemigo(3, 770);
                break;

            case 9:
                agregarEnemigo(3, 250);
                agregarEnemigo(3, 700);
                break;
        }

        proximaDistanciaEncuentro += intervalos[siguienteEncuentro];
        siguienteEncuentro++;

        if (siguienteEncuentro >= 10) {
            siguienteEncuentro = 0;
        }
    }

    private void agregarEnemigo(int tipo, int xPreferido) {
        int[] posiciones = {
            xPreferido, 100, 300, 500, 700, 900
        };

        for (int x : posiciones) {
            Enemigo enemigoNuevo = new Enemigo(x, -100, tipo);
            Rectangle areaEnemigo = enemigoNuevo.obtenerRectangulo();

            if (!hayColisionConObstaculos(areaEnemigo)) {
                enemigos.add(enemigoNuevo);
                return;
            }
        }
    }

    private void generarSeccionBosque() {
        int y = -100;

        switch (patronBosque) {
            case 0:
                obstaculos.add(new Obstaculo(150, y, 65, 80, "arbol"));
                obstaculos.add(new Obstaculo(480, y - 35, 65, 55, "arbusto"));
                obstaculos.add(new Obstaculo(790, y, 65, 80, "arbol"));
                break;

            case 1:
                obstaculos.add(new Obstaculo(270, y - 20, 65, 55, "arbusto"));
                obstaculos.add(new Obstaculo(590, y, 65, 80, "arbol"));
                obstaculos.add(new Obstaculo(830, y - 25, 65, 55, "arbusto"));
                break;

            case 2:
                obstaculos.add(new Obstaculo(100, y, 65, 80, "arbol"));
                obstaculos.add(new Obstaculo(390, y - 25, 65, 55, "arbusto"));
                obstaculos.add(new Obstaculo(700, y, 65, 80, "arbol"));
                break;
        }

        patronBosque++;

        if (patronBosque > 2) {
            patronBosque = 0;
        }
    }

    public static boolean hayColisionConObstaculos(Rectangle jugador) {
        if (obstaculos == null) {
            return false;
        }

        for (Obstaculo obstaculo : obstaculos) {
            if (jugador.intersects(obstaculo.obtenerRectangulo().getBoundsInLocal())) {
                return true;
            }
        }

        return false;
    }
}
