package edu.masanz.da.prog.oso.fx;

import edu.masanz.da.prog.oso.model.Jugada;
import javafx.event.Event;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import static edu.masanz.da.prog.oso.fx.Conf.*;

public class EntradaFx {

    public static Jugada getMovimiento(Event e, int turno) {
        if (e instanceof MouseEvent) {
            MouseEvent me = (MouseEvent) e;
            char c = L;
            if ( me.getButton() == MouseButton.PRIMARY ) {
                c = turno == 0 ? O : U;
            }
            if (    me.getButton() == MouseButton.SECONDARY ||
                    me.isControlDown() ||
                    me.getButton() == MouseButton.MIDDLE ||
                    me.isSecondaryButtonDown() ) {
                c = turno == 0 ? S : Z;
            }
            if (c != L) {
                double x = ((MouseEvent)e).getSceneX();
                double y = ((MouseEvent)e).getSceneY();
                if (x>AX && x<AX+WIDTH && y>AY && y<AY+HEIGHT){
                    int fila = ((int)y-(int)AY) / (int)H;
                    int columna = ((int)x-(int)AX) / (int)W;
                    return new Jugada(fila, columna, c);
                }
            }
        }
        return null;
    }

}
