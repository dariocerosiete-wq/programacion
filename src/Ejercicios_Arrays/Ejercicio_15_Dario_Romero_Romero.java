package Ejercicios_Arrays;

import java.util.Arrays;
import java.util.Scanner;

/*
Escribe de nuevo el A6 usando Arrays.fill para llenar el vector y Arrays.toString para mostrarlo.
 */
public class Ejercicio_15_Dario_Romero_Romero {
    public static void main(String[] args) {
        int n, m;
        Scanner sc = new Scanner(System.in);

        System.out.print("Intoruduzca el tamaño del array: ");
        n = sc.nextInt();

        System.out.print("Introuduzca las posiciones del array: ");
        m = sc.nextInt();

        // Creando el array con lo que me ha dicho el usuario
        int[] vector = new int[n];

        //Usando array.fill: rellena los elementos de un array (arreglo) con un valor estático,
        // ya sea en todoo el arreglo o dentro de un rango de índices

        //Me he ahorrado 3 lineas mas y al mostrar el resultado tres lineas mas n lo entendido muy bien
        //Porque lo he usado por primera vez pero se me esta quedando con la copla
        Arrays.fill(vector, m);

        //Resultadooo
        System.out.print(Arrays.toString(vector));
    }
}

