package edu.masanz.da.prog.oso.model;

import java.util.Arrays;

import static edu.masanz.da.prog.oso.fx.Conf.*;

public class Tablero {
    private int numFilas;       // height
    private int numColumnas;    // width
    private char[][] matriz;    // [fila][columna]  !!!
    private int celdasLibres;


    public Tablero(int numFilas, int numColumnas){
        this.numFilas = numFilas;
        this.numColumnas = numColumnas;
        matriz = new char[numFilas][numColumnas];
//        inicializarTablero();
    }

    public char[][] getMatriz(){
        return matriz;
    }

    public void limpiarTablero() {
        celdasLibres = numColumnas * numFilas;
        for (int i = 0; i < numFilas; i++) {
            for (int j = 0; j < numColumnas; j++) {
                matriz[i][j] = L;
            }
        }
    }

    public void inicializarTablero(){
        celdasLibres = 0;
        for (int i = 0; i < numFilas; i++) {
            for (int j = 0; j < numColumnas; j++) {
                int rnd = (int) (Math.random()*6);
                switch (rnd){
                    case 0:
                    case 1:
                        matriz[i][j] = O;
                        break;
                    case 2:
                        matriz[i][j] = S;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        matriz[i][j] = L;
                        celdasLibres++;
                }
            }
        }
    }

    public boolean estaFinalizado(){
        return celdasLibres == 0;
    }

    public Oso[] agregar(Jugada jugada){
        return agregar(jugada.getFila(), jugada.getColumna(), jugada.getLetra());
    }

    public Oso[] agregar(int fila, int columna, char letra) {
        int n = 0;
        Oso[] osos = new Oso[0];
        celdasLibres--;
        matriz[fila][columna] = letra;
        if (letra == O || letra == U) {
            osos = calcularOsos(fila, columna);
        }
        if (letra == S || letra == Z) {
            osos = calcularoSos(fila, columna);
        }
        return osos;
    }

    private boolean esPosicionValida(int f, int c) {
        return f>=0 && f<numFilas && c>=0 && c<numColumnas;
    }

    public boolean estaPosicionLibre(int f, int c) {
        return esPosicionValida(f, c) && matriz[f][c] == ' ';
    }

    public boolean estaPosicionLibre(Posicion p) {
        return estaPosicionLibre(p.getFila(), p.getColumna());
    }

    private boolean esOso(int f0, int c0, int f1, int c1, int f2, int c2) {
        return  esPosicionValida(f0,c0) &&
                esPosicionValida(f1,c1) &&
                esPosicionValida(f2,c2) &&
                (matriz[f0][c0] == O || matriz[f0][c0] == U) &&
                (matriz[f1][c1] == S || matriz[f1][c1] == Z) &&
                (matriz[f2][c2] == O || matriz[f2][c2] == U);
    }

    private Oso[] calcularoSos(int f, int c) {
        int n = 0;
        Oso[] osos = new Oso[4];
        // diagonal izquierda arriba a derecha abajo
        if (            esOso(f-1,c-1, f, c,f+1,c+1)) {
            osos[n] = new Oso(f-1,c-1, f, c,f+1,c+1);
            n++;
        }
        // vertical arriba a abajo
        if (            esOso(f-1, c, f, c,f+1, c)) {
            osos[n] = new Oso(f-1, c, f, c,f+1, c);
            n++;
        }
        // diagonal derecha arriba a izquierda abajo
        if (            esOso(f-1,c+1, f, c,f+1,c-1)) {
            osos[n] = new Oso(f-1,c+1, f, c,f+1,c-1);
            n++;
        }
        // horizontal izquierda a derecha
        if (            esOso(f,c-1, f, c, f,c+1)) {
            osos[n] = new Oso(f,c-1, f, c, f,c+1);
            n++;
        }
        return Arrays.copyOf(osos, n);
    }

    private Oso[] calcularOsos(int f, int c) {
        int n = 0;
        Oso[] osos = new Oso[8];
        // diagonal izquierda arriba
        if (            esOso(f-2,c-2,f-1,c-1, f, c)){
            osos[n] = new Oso(f-2,c-2,f-1,c-1, f, c);
            n++;
        }
        // vertical arriba
        if (            esOso(f-2,c,f-1,c, f, c)){
            osos[n] = new Oso(f-2,c,f-1,c, f, c);
            n++;
        }
        // diagonal derecha arriba
        if (            esOso(f-2,c+2, f-1 , c+1, f, c)){
            osos[n] = new Oso(f-2,c+2, f-1 , c+1, f, c);
            n++;
        }
        // horizontal izquierda
        if (            esOso(f,c-2, f,c-1, f, c)){
            osos[n] = new Oso(f,c-2, f,c-1, f, c);
            n++;
        }
        //  horizontal derecha
        if (            esOso(f, c, f, c+1, f, c+2)){
            osos[n] = new Oso(f, c, f, c+1, f, c+2);
            n++;
        }
        // diagonal izquierda abajo
        if (            esOso(f, c, f+1, c-1, f+2, c-2)){
            osos[n] = new Oso(f, c, f+1, c-1, f+2, c-2);
            n++;
        }
        // vertical abajo
        if (            esOso(f, c, f+1, c, f+2, c)){
            osos[n] = new Oso(f, c, f+1, c, f+2, c);
            n++;
        }
        // diagonal derecha abajo
        if (            esOso(f, c, f+1, c+1, f+2, c+2)){
            osos[n] = new Oso(f, c, f+1, c+1, f+2, c+2);
            n++;
        }
        return Arrays.copyOf(osos, n);
    }

}
