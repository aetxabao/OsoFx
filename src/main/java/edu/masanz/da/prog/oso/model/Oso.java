package edu.masanz.da.prog.oso.model;

public class Oso {

    private Posicion[] posiciones = new Posicion[3];

    public Oso(int f0, int c0, int f1, int c1, int f2, int c2){
        posiciones[0] = new Posicion(f0,c0);
        posiciones[1] = new Posicion(f1,c1);
        posiciones[2] = new Posicion(f2,c2);
    }

    public int getDesdeX(){
        return posiciones[0].getColumna();
    }

    public int getDesdeY(){
        return posiciones[0].getFila();
    }

    public int getHastaX(){
        return posiciones[2].getColumna();
    }

    public int getHastaY(){
        return posiciones[2].getFila();
    }


    public String toString(){
        return "["+posiciones[0].toString()+","+
                   posiciones[1].toString()+","+
                   posiciones[2].toString()+"]";
    }

}
