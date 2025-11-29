package edu.masanz.da.prog.oso.model;

public class Jugada {

    private int fila;    // y
    private int columna; // x
    private char letra;

    public Jugada() {
        fila = 0;
        columna = 0;
        letra = '.';
    }

    public Jugada(int fila, int columna, char letra){
        this.fila = fila;
        this.columna = columna;
        this.letra = letra;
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

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public Posicion getPosicion() {
        return new Posicion(fila, columna);
    }

    public void setPosicion(Posicion p) {
        this.fila = p.getFila();
        this.columna = p.getColumna();
    }

    public String toString(){
        return String.format("(f:%d,c:%d,v:%c)", fila, columna, letra);
    }

}
