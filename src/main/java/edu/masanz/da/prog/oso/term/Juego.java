package edu.masanz.da.prog.oso.term;

import edu.masanz.da.prog.oso.model.Jugadores;
import edu.masanz.da.prog.oso.model.Oso;
import edu.masanz.da.prog.oso.model.Tablero;

public class Juego {

    private Tablero tablero;
    private Jugadores jugadores;

    public static void main(String[] args) {
        Juego juego = new Juego();
        juego.run();
    }

    public void run() {
        inicio();
        gameLoop();
        fin();
    }

    private void inicio() {
        int numJugadores = Gui.leerEntero("Numero de jugadores", 2, 8);
        String[] nombres = new String[numJugadores];
        for (int i = 0; i < numJugadores; i++) {
            nombres[i] = Gui.leerString("Nombre jugador " + (i+1));
        }
        int numFilas = Gui.leerEntero("Numero de filas", 3, 10);
        int numColumnas = Gui.leerEntero("Numero de columnas", 3, 10);
        tablero = new Tablero(numFilas, numColumnas);
        tablero.inicializarTablero();
        Gui.pinta(tablero.getMatriz());
        int maxOsos = (int) ((numFilas * numColumnas) / 1.5);
        jugadores = new Jugadores(nombres, maxOsos);
        jugadores.inicializarTurno();
    }

    private void gameLoop() {
        int fila = 0, columna = 0;
        char letra;
        Oso[] osos;
        boolean b;
        int numFilas = tablero.getMatriz().length;
        int numColumnas = tablero.getMatriz()[0].length;
        while ( !tablero.estaFinalizado() ) {
            b = false;
            System.out.printf("Jugador %s:\n",jugadores.nombreJugadorTurno());
            while (!b) {
                fila = Gui.leerEntero("Numero de fila", 0, numFilas-1);
                columna = Gui.leerEntero("Numero de columna", 0, numColumnas - 1);
                b = tablero.estaPosicionLibre(fila,columna);
            }
            letra = Gui.leerCaracter("Letra [O|S]", "OSos");
            osos = tablero.agregar(fila, columna, letra);
            jugadores.agregarOsos(osos);
            System.out.printf("Has descubierto %d, llevas %d oso\n",
                    osos.length, jugadores.numeroOsosJugadorTurno());
            if (osos.length == 0){
                jugadores.avanzarTurno();
            }
            Gui.pinta(tablero.getMatriz());
        }
    }

    private void fin() {
        System.out.println("RESULTADO:");
        System.out.println(jugadores.toString());
    }

}
