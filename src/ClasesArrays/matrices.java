package ClasesArrays;

import java.sql.SQLOutput;
import java.util.Arrays;

public class matrices {
    static void main(String[] args) {
        int[][] tablaNumeros = {
                {1, 3, 2, 4, 5, 6, 7, 8, 9, 11, 12, 75, 76, 74},
                {200, 100, 150, 101, 102, 4000, 3000}
        };

        Arrays.sort(tablaNumeros[0]);
        Arrays.sort(tablaNumeros[1]);

        System.out.println(Arrays.toString(tablaNumeros[0]));
        System.out.println(Arrays.toString(tablaNumeros[1]));

    }
}
