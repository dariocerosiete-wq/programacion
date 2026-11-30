package Ejercicios_Arrays;

import java.util.Arrays;
import java.util.Scanner;

/*
Escribe un programa que pida 20 enteros,
guarde los 10 primeros en un vector y los 10 últimos en otro, y diga si los dos vectores son iguales.
 */
public class Ejercicio_17_Dario_Romero_Romero {
    public static void main(String[] args) {

        int [] numFutbolistas = new int [10];
        int [] clubes = new int [10];
        Scanner sc = new Scanner (System.in);

        System.out.println("Introduce los 10  valores de los futbolistas");
        for (int i = 0; i < numFutbolistas.length; i++) {
            System.out.print("Valor " + i + " ");
            numFutbolistas[i] = sc.nextInt();
        }

        System.out.println("Introduce los 10  valores de los clubes");
        for (int i = 0; i < clubes.length; i++) {
            System.out.print("Valor " + i + " ");
            clubes[i] = sc.nextInt();
        }

        if(Arrays.equals(numFutbolistas, clubes)){
            System.out.println("Los arrays son iguales");
        }else{
            System.out.println("Los arrays no son iguales");
        }

    }
}
