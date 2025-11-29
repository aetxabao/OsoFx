package edu.masanz.da.prog.oso.model;

public class Posicion {

    private int fila;
    private int columna;

    public Posicion() {
        fila = 0;
        columna = 0;
    }

    public Posicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public String toString() {
        return "{f:" + this.fila + ",c:" + this.columna + "}";
    }

}