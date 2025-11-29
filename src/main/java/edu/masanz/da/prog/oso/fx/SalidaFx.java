package edu.masanz.da.prog.oso.fx;

import edu.masanz.da.prog.oso.term.Gui;
import edu.masanz.da.prog.oso.util.Rect;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

import edu.masanz.da.prog.oso.model.*;
import static edu.masanz.da.prog.oso.fx.Conf.*;

public class SalidaFx {

    public static void pintaPortada(GraphicsContext gc) {
        pintaTitulo(gc, O_S_O, VERDE);
        pintaImagen(gc);
        pintaPieInicio(gc);
    }

    private static void pintaImagen(GraphicsContext gc) {
        Image img = PORTADA;
        Rect src = new Rect(0, 0, (int) (img.getWidth()), (int) (img.getHeight()));
        int x1 = (int) (AX);
        int y1 = (int) (AY);
        int x2 = (int) (AX + WIDTH);
        int y2 = (int) (AY + 3 * H + HEIGHT);
        Rect dst = new Rect(x1, y1, x2, y2);
        gc.drawImage(img, src.left, src.top, src.width(), src.height(),
                dst.left, dst.top, dst.width(), dst.height());
    }

    private static void pintaTitulo(GraphicsContext gc, String titulo, Color color) {
        int t = 27;
        int e = (t - titulo.length()) / 2;
        String txt = " ".repeat(Math.max(0, e)) + titulo + " ".repeat(Math.max(0, e));
        gc.setStroke( NEGRO );
        double a = 13;
        double ay = 25;
        gc.setFill(color);
        gc.fillRect(a, a, CANVAS_WIDTH-2*a ,3*ay);
        gc.strokeRoundRect(a, a, CANVAS_WIDTH-2*a ,3*ay, 5,5);
        gc.setFill( BLANCO );
        gc.fillRect(2*a, 2*a, CANVAS_WIDTH-4*a ,3*ay-2*a);
        gc.strokeRoundRect(2*a, 2*a, CANVAS_WIDTH-4*a ,3*ay-2*a, 5,5);
        gc.setFill( NEGRO );
        gc.setFont( Font.font( "Courier New", FontWeight.NORMAL, 18 ) );
        gc.fillText( txt, a, 4*a );
    }

    public static void pinta(GraphicsContext gc, Tablero tablero, Jugadores jugadores) {

        pintaEncabezado(gc, jugadores, tablero.estaFinalizado(), jugadores.getGanadores());

        // tablero
        gc.setFill( GRIS );
        gc.setStroke( NEGRO );
        gc.setLineWidth(1);
        gc.fillRect(AX, AY, WIDTH ,HEIGHT);
        gc.strokeRoundRect(AX, AY, WIDTH ,HEIGHT, 0,0);
        gc.stroke();

        // grid
        gc.setLineWidth(1);
        for (int i = 0; i <= FILAS; i++) {
            gc.strokeLine(AX, AY + i * H, AX + WIDTH, AY + i * H);
        }
        for (int j = 0; j <= COLUMNAS; j++) {
            gc.strokeLine(AX + j * W, AY,AX + j * W, AY + HEIGHT);
        }

        // letras
        gc.setFont( Font.font( "Courier New", FontWeight.NORMAL, 18 ) );
        gc.setFill( NEGRO );
        char[][] m = tablero.getMatriz();
        for (int i = 0; i < m.length; i++) {                    // i, filas, y
            for (int j = 0; j < m[0].length; j++) {                 // j, columnas, x
                if (m[i][j] == O || m[i][j] == S) {
                    gc.setFill( ROJO );
                } else if (m[i][j] == U || m[i][j] == Z) {
                    gc.setFill( AZUL );
                }
                gc.fillText( String.valueOf(m[i][j]).toUpperCase(), AX+18+j*W, AY+32+i*H ); // x, y !!!
            }
        }

        // osos
        Oso[] osos;
        int n;
        Color[] colores = { ROJO, AZUL };
        gc.setLineWidth(1);
        int[] axs = { 20, 30 };
        int[] ays = { 10, 40 };
        for (int i = 0; i < 2; i++) {
            osos = jugadores.getOsosJugador(i);
            n = jugadores.getPuntosJugador(i);
            gc.setStroke( colores[i] );
            int ax = axs[i];
            int ay = ays[i];
            for (int j = 0; j < n; j++) {
                Oso oso = osos[j];
                int x1 = oso.getDesdeX();
                int y1 = oso.getDesdeY();
                int x2 = oso.getHastaX();
                int y2 = oso.getHastaY();
                gc.strokeLine(AX + x1 * W + ax, AY + y1 * H + ay,
                             AX + x2 * W + ax, AY + y2 * H + ay);
            }
        }

        Gui.pinta(m);

        pintaPie(gc, jugadores, tablero.estaFinalizado());

    }

    private static void pintaEncabezado(GraphicsContext gc, Jugadores jugadores, boolean terminado, int[] ganadores) {
        if ( !terminado ) {
            if (jugadores.getTurno() == 0) {
                pintaTitulo(gc, O_S_O, ROJO );
            }else {
                pintaTitulo(gc, O_S_O, AZUL );
            }
        }else {
            int ganador = -1;
            if (ganadores.length == 2) {
                ganador = -1; // empate
            }
            if (ganadores.length == 1) {
                ganador = ganadores[0];
            }
            if (ganador == 0) {
                pintaTitulo(gc, FIN, ROJO );
            }else if (ganador == 1) {
                pintaTitulo(gc, FIN, AZUL );
            }else {
                pintaTitulo(gc, FIN, NEGRO );
            }
        }
    }

    private static void pintaPieInicio(GraphicsContext gc) {
        // limpiar área pie
        gc.setStroke( BLANCO );
        gc.setFill( BLANCO );
        gc.fillRect(AX, AY + HEIGHT, WIDTH , 2 * H);
        // línea texto 1
        gc.setFill( NEGRO );
        String s = "Haz click para empezar";
        int t = 27;
        int e = (t - s.length()) / 2;
        String txt = " ".repeat(Math.max(0, e)) + s + " ".repeat(Math.max(0, e));
        double a = 13;
        gc.fillText( txt, a, AY + HEIGHT + H);
        // línea texto 2
        s = "O: Click izda  X: Click dcha";
        e = (t - s.length()) / 2;
        txt = " ".repeat(Math.max(0, e)) + s + " ".repeat(Math.max(0, e));
        gc.fillText( txt, a, AY + HEIGHT + H / 2 + 4*a );
    }

    private static void pintaPie(GraphicsContext gc, Jugadores jugadores, boolean estaTerminado) {
        // limpiar área pie
        gc.setStroke( BLANCO );
        gc.setFill( BLANCO );
        gc.fillRect(AX, AY + HEIGHT, WIDTH , 2 * H);
        // puntuación jugador rojo
        int x1 = (int) (AX + W / 2);
        int y1 = (int) (AY + HEIGHT + H );
        gc.setFill( ROJO );
        gc.fillText(OSO, x1, y1 );
        x1 = (int) (x1 + 1 * W);
        gc.fillText(String.valueOf(jugadores.getPuntosJugador(0)), x1, y1 );
        // puntuación jugador azul
        int x2 = (int) (AX + COLUMNAS / 2 * W + W / 2);
        int y2 = (int) (AY + HEIGHT + H );
        gc.setFill( AZUL );
        gc.fillText(OSO, x2, y2 );
        x2 = (int) (x2 + 1 * W);
        gc.fillText(String.valueOf(jugadores.getPuntosJugador(1)), x2, y2 );
        //
        if (estaTerminado) {
            pintaPieGanador(gc, jugadores);
        } else {
            pintaPieTurno(gc, jugadores);
        }
    }

    private static void pintaPieTurno(GraphicsContext gc, Jugadores jugadores) {
        String s = "Turno " + ( jugadores.getTurno()==0 ? "ROJO" : "AZUL" );
        int t = 27;
        int e = (t - s.length()) / 2;
        String txt = " ".repeat(Math.max(0, e)) + s + " ".repeat(Math.max(0, e));
        double a = 13;
        if (jugadores.getTurno() == 0) {
            gc.setFill( ROJO );
        } else {
            gc.setFill( AZUL );
        }
        gc.fillText( txt, a, AY + HEIGHT + H / 2 + 4*a );
    }

    private static void pintaPieGanador(GraphicsContext gc, Jugadores jugadores) {
        String s;
        if (jugadores.getGanador() == 0) {
            gc.setFill( ROJO );
            s = "GANADOR ROJO";
        } else if (jugadores.getGanador() == 1) {
            gc.setFill( AZUL );
            s = "GANADOR AZUL";
        } else {
            gc.setFill( NEGRO );
            s = "EMPATE";
        }
        int t = 27;
        int e = (t - s.length()) / 2;
        String txt = " ".repeat(Math.max(0, e)) + s + " ".repeat(Math.max(0, e));
        double a = 13;
        gc.fillText( txt, a, AY + HEIGHT + H / 2 + 4*a );
    }

    public static void pintaFin(GraphicsContext gc, Jugadores jugadores) {
        Gui.escribir("RESULTADO:");
        Gui.escribir(jugadores.toString());
    }
}
