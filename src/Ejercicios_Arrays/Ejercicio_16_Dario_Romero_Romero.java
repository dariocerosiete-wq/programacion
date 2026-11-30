package Ejercicios_Arrays;

import java.util.Arrays;

/*
Escribe de nuevo el A14 usando Arrays.fill sobre tramos del vector.
 */
public class Ejercicio_16_Dario_Romero_Romero {
    public static void main(String[] args) {

        int tamaño = 0;
        for (int i = 1; i <= 10; i++) {
            tamaño += i;
        }

        int[] vector = new int[tamaño];

        //Me he ahorrado el bucle de repiticion he echo una nueva variable fin que suma el inicio + el numero
        //Despues se pone el array, despues el inicio, el fin y despues el numero y el inici es igual que al fin

        int inicio = 0;
        for (int numero = 1; numero <= 10; numero++) {
            int fin = inicio + numero;
            Arrays.fill(vector, inicio, fin, numero);
            inicio = fin;
        }

        System.out.println("Tamaño calculado: " + tamaño);
        System.out.println("Secuencia: " + Arrays.toString(vector));
    }
}
