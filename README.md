# OsoFx

Juego desarrollado para funcionar en modo terminal y con JavaFX basado en el famoso juego de papel llamado "OSO". También puede ser conoocido como "SOS" u "OXO".

## Descripción

El objetivo del juego es colocar 'O's y 'S's en un tablero intentando formar el máximo número total de palabras "OSO" en cualquier dirección (horizontal, vertical y diagonal). Cada vez que se forma al menos una palabra se repite turno. Si no se ha formado ningún "OSO" se pasa el turno al siguiente jugador tras haber colocado la letra correspondiente.

En modo terminal se permite jugar de 2 a 8 jugadores. Cada jugador debe indicando las coordenadas y el valor ('O'/'S') a colocar.

En modo JavaFX sólo hay dos jugadores, el tablero es de 6x6 y se usan el botón izquierdo para colocar una 'O' y el derecho para colocar una 'S'.

![image info](./doc/oso-ganador-fx.png)

En este versión del juego el jugador debe poner una 'O' o una 'S' en cualquier casilla vacía del tablero cuando es su turno.

## Consideraciones

El código está pensado para practicar arrays.
