package edu.masanz.da.prog.oso.fx;

import javafx.event.Event;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.application.Application;
import edu.masanz.da.prog.oso.model.*;
import static edu.masanz.da.prog.oso.fx.Conf.*;

public class JuegoFx extends Application {
    private static boolean jugando;
    private static Tablero tablero;
    private static Jugadores jugadores;
    private static GraphicsContext gc;

    public static void main(String[] args)
    {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        setUp(stage);
        portada();
        stage.show();
    }

    private void setUp(Stage stage) {
        stage.setTitle(OSO);
        stage.setResizable(false);

        Group root = new Group();
        Scene scene = new Scene( root );
        stage.setScene( scene );

        Canvas canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        root.getChildren().add( canvas );

        gc = canvas.getGraphicsContext2D();

        scene.setOnKeyReleased(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                stage.close();
            }
        });

        scene.setOnMousePressed(JuegoFx::manejaEvento);
    }

    private static void portada() {
        jugando = false;
        SalidaFx.pintaPortada(gc);
    }

    private static void manejaEvento(Event e) {
        if (!jugando) {
            inicio();
        }else{
            Jugada jugada = EntradaFx.getMovimiento(e, jugadores.getTurno());
            juega(jugada);
        }
    }

    private static void inicio() {
        jugando = true;
        tablero = new Tablero(FILAS, COLUMNAS);
        tablero.limpiarTablero();
        jugadores = new Jugadores(FILAS, COLUMNAS);
        jugadores.inicializarTurno();
        SalidaFx.pinta(gc, tablero, jugadores);
    }

    private static void juega(Jugada jugada) {
        if (jugada == null) { return; }
        System.out.println(jugada);
        if ( tablero.estaPosicionLibre(jugada.getPosicion()) ){
            Oso[] osos = tablero.agregar(jugada);
            jugadores.agregarOsos(osos);
            if ( !tablero.estaFinalizado() ) {
                if (osos.length == 0){
                    jugadores.avanzarTurno();
                }
            } else {
                fin();
            }
            SalidaFx.pinta(gc, tablero, jugadores);
        }
    }

    private static void fin() {
        jugando = false;
        SalidaFx.pintaFin(gc, jugadores);
    }

}
