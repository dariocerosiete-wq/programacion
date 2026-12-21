package ClasesArrays;

import java.util.Scanner;

/*
Hacer un programa para pedir una frase O PALABRA USANDO ARRAYS y digais si es palindromo = ARENERA, ACURRUCA, RAYAR
 */
public class Busqueda2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase o palabra para a ver si hay palabras palindromas: ");
        String frase = sc.nextLine();

        frase = frase.toLowerCase()
                .replace(" ", "")
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u");


        char[] frase1 = frase.toCharArray();
        int contador = frase1.length - 1;

        boolean esPalindroma = true;


        for (int i = 0; i < frase1.length; i++) {
            if (frase1[i] != frase1[contador--]) {
                esPalindroma = false;
                break;
            }
        }

        String texto =
                esPalindroma ? //La condicion
                        "es palindroma" : //Si
                        "no es palindroma"; //No


        System.out.println("La palabra o frase " + frase + " " + texto);
    }
}
