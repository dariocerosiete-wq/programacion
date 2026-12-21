package ClasesArrays;

import java.util.Arrays;

public class ejemploPorFila {
    static void main(String[] args) {
        String[] frutas = {
                "Platano",
                "Fresa",
                "Melon",
                "Manzana",
                "Pera",
                "Uvas"
        };

        Arrays.fill(frutas, 3, frutas.length, "sin definir");
    }
}
