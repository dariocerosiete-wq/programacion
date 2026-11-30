package Ejercicios_Arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

/*
Escribe un programa que muestre el ranking de un torneo de ajedrez con 8 jugadores. Pedirá la puntuación
de cada jugador —valores enteros, habitualmente entre 1000 y 2800— y mostrará las puntuaciones ordenadas de mayor a menor.
 */
public class Ejercicio_19_Dario_Romero_Romero {
    public static void main(String[] args) {
            Integer[] jugadores = new Integer[8];
            Scanner sc = new Scanner(System.in);

            for (int i = 0; i < jugadores.length; i++) {
                System.out.print("Introduce la puntuación del jugador número " + (i + 1) + ": ");
                jugadores[i] = sc.nextInt();
            }

            Arrays.sort(jugadores, Collections.reverseOrder());

            System.out.print("El ranking quedaría así de los 8 jugadores: " + Arrays.toString(jugadores));
            sc.close();
        }
}
