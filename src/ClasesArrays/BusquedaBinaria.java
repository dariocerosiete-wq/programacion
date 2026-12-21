package ClasesArrays;

import java.util.Arrays;

public class BusquedaBinaria {
    static void main(String[] args) {
        String[] frutas = {
                "Platano",
                "Fresa",
                "Melon",
                "Arandanos",
                "Manzana",
                "Pera",
                "Uvas"
        };

        System.out.println("Lista de numeros ordenadas: " + Arrays.toString(frutas));
        Arrays.sort(frutas);

        System.out.println("¿Hay peras en mi lista?");
        System.out.println(Arrays.binarySearch(frutas, "Pera") >= 0 ? "Si" : "No");

        System.out.println("Hay kiwi en mi lista");
        System.out.println(Arrays.binarySearch(frutas, "Kiwi") >= 0 ? "Si" : "No");
    }
}
