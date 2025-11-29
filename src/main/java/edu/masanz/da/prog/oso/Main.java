package edu.masanz.da.prog.oso;

import edu.masanz.da.prog.oso.fx.JuegoFx;
import edu.masanz.da.prog.oso.term.Juego;

/*
mvn package
/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home/bin/jpackage --name OsoFx --icon src/main/resources/edu/masanz/da/prog/oso/img/icon.icns --input target --main-jar OsoFx-1.0-SNAPSHOT.jar --main-class edu.masanz.da.prog.oso.Main
 */
public class Main {
    public static void main(String[] args) {
//        Juego.main(args);
        JuegoFx.main(args);
    }
}

