package edu.masanz.da.prog.oso.model;

import java.util.Arrays;

public class Jugadores {

    private String[] nombres;
    private int[] puntos;
    private Oso[][] osos;
    private int turno;

    public Jugadores(){
        this(100);
    }

    public Jugadores(int maxOsos){
        this.nombres = new String[]{"A", "B"};
        puntos = new int[2];
        osos = new Oso[2][maxOsos];
    }

    public Jugadores(int filas, int columnas){
        this((int) ((filas * columnas) / 1.5));
    }

    public Jugadores(String[] nombres, int maxOsos){
        this.nombres = nombres;
        puntos = new int[nombres.length];
        osos = new Oso[nombres.length][maxOsos];
    }

    public int getTotal() {
        return puntos.length;
    }

    public int inicializarTurno(){
        turno = (int) (Math.random() * puntos.length);
        return turno;
    }

    public int getTurno(){
        return turno;
    }

    public void avanzarTurno(){
        turno = (turno+1) % getTotal();
    }
    public String nombreJugadorTurno(){
        return nombres[turno];
    }

    public int numeroOsosJugadorTurno(){
        return puntos[turno];
    }

    public void agregarOsos(Oso[] osos){
        for (int i = 0; i < osos.length; i++) {
            this.osos[turno][puntos[turno]] = osos[i];
            puntos[turno]++;
        }
    }

    public Oso[] getOsosJugador(int i) {
        return osos[i];
    }

    public int getPuntosJugador(int i) {
        return puntos[i];
    }

    public int[] getGanadores() {
        int[] ganadores = new int[getTotal()];
        int maxPuntos = -1;
        int cnt = 0;
        for (int i = 0; i < getTotal(); i++) {
            if (puntos[i] > maxPuntos){
                cnt = 0;
                ganadores[cnt++] = i;
                maxPuntos = puntos[i];
            }else if (puntos[i] == maxPuntos){
                ganadores[cnt++] = i;
            }
        }
        return Arrays.copyOf(ganadores, cnt);
    }

    public int getGanador() {
        int[] ganadores = getGanadores();
        if (ganadores.length == 1){
            return ganadores[0];
        }
        return -1;
    }

    public String toString(){
        String s = "";
        for (int i = 0; i < getTotal(); i++) {
            s += String.format("%-10s %2d: %s\n", nombres[i], puntos[i], ososToString(osos[i], puntos[i]) );
        }
        return s;
    }

    private String ososToString(Oso[] os, int n){
        String s = "[";
        if (n>0){
            s += os[0].toString();
        }
        for (int i = 1; i < n; i++) {
            s+= "," + os[i].toString();
        }
        s+="]";
        return s;
    }

}
