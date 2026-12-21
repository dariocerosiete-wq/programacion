package ClasesArrays;

import java.util.Arrays;

public class ejemploOrdenar {
    static void main(String[] args) {
//        int [] numero = {2,4,1,5,6,7,8,9,33,44,41};
//        System.out.println("Lista de numeros desordenados: " + Arrays.toString(numero));
//        Arrays.sort(numero);
//        System.out.println("Lista de numeros ordenados: " + Arrays.toString(numero));

        String[] frutas = {
                "Platano",
                "Fresa",
                "Melon",
                "Arandanos",
                "Manzana",
                "Pera",
                "Uvas"
        };

        System.out.println("Lista de numeros desordenados: " + Arrays.toString(frutas));
        Arrays.sort(frutas);
        System.out.println("Lista de numeros ordenados: " + Arrays.toString(frutas));

    }
}
