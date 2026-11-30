package Ejercicios_Arrays;

import java.util.Arrays;

/*
Escribe un programa que cree un vector de 30 enteros aleatorios entre 0 y 9, con (int) (Math.random() * 10), lo ordene y lo muestre.
 */
public class Ejercicio_18_Dario_Romero_Romero {
    public static void main(String[] args) {
        int vector [] = new int [30];

        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 10);
        }

        Arrays.sort(vector);
        System.out.print(Arrays.toString(vector));
    }
}
