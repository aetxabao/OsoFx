package edu.masanz.da.prog.oso.term;

import java.util.Scanner;

public class Gui {

    private static Scanner teclado = new Scanner(System.in);

    public static int leerEntero(String txt, int min, int max) {
        int v = -1;
        while (v < min || v > max) {
            System.out.printf("%s [%d-%d]: ", txt, min, max);
            v = teclado.nextInt();
        }
        teclado.nextLine();
        return v;
    }

    public static String leerString(String txt){
        String s = "";
        while (s.length() < 1) {
            System.out.printf("%s: ", txt);
            s = teclado.nextLine();
        }
        return s;
    }

    public static char leerCaracter(String txt, String options){
        char c;
        String s;
        while (true) {
            System.out.printf("%s: ", txt);
            s = teclado.nextLine().trim();
            if (s.length() == 0) {
                continue;
            }
            c = s.toUpperCase().charAt(0);
            if (options.toUpperCase().indexOf(c) >= 0){
                return c;
            }
        }
    }

    public static void pinta(char[][] matriz) {
        int numFilas = matriz.length;
        int numColumnas = matriz[0].length;
        System.out.print("    ");
        for (int j = 0; j < numColumnas; j++) {
            System.out.printf(" %d  ", j);
        }
        System.out.println();
        System.out.print("   |");
        for (int j = 0; j < numColumnas; j++) {
            System.out.print("---|");
        }
        System.out.println();
        for (int i = 0; i < numFilas; i++) {
            System.out.printf(" %d |", i);
            for (int j = 0; j < numColumnas; j++) {
                System.out.printf(" %c |", matriz[i][j]);
            }
            System.out.println();
            System.out.print("   |");
            for (int j = 0; j < numColumnas; j++) {
                System.out.print("---|");
            }
            System.out.println();
        }
    }

    public static void escribir(String s) {
        System.out.println(s);
    }

}
