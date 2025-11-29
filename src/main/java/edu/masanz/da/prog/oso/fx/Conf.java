package edu.masanz.da.prog.oso.fx;

import edu.masanz.da.prog.oso.Main;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Conf {

    public static final Image PORTADA = new Image(Main.class.getResource("img/oso.png").toString());
    public static final Color ROJO = Color.RED;
    public static final Color AZUL = Color.DARKBLUE;
    public static final Color VERDE = Color.GREEN;
    public static final Color BLANCO = Color.WHITE;
    public static final Color NEGRO = Color.BLACK;
    public static final Color GRIS = Color.LIGHTGRAY;
    public static final String O_S_O = "O S O";
    public static final String OSO = "OSO";
    public static final String FIN = "FIN";


    public static final char L = ' ';
    public static final char S = 'S';
    public static final char O = 'O';
    public static final char Z = 's';
    public static final char U = 'o';


    public static final int FILAS = 6;
    public static final int COLUMNAS = 6;
    public static final double W = 50;
    public static final double H = 50;
    public static final double AX = W / 4;
    public static final double AY = 2 * H;
    public static final double WIDTH = W * COLUMNAS;
    public static final double HEIGHT = W * FILAS;
    public static final int CANVAS_WIDTH = (int) (WIDTH + AX * 2);
    public static final int CANVAS_HEIGHT = (int) (HEIGHT + AY * 2);

}
