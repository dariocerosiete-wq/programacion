package EJERCICIO_VERSION_A;

import java.util.Scanner;

public class AlquilerBici {
    static void main(String[] args) {

        final int U = 6, M = 9, E = 15, HORAS_MINIMAS = 1, HORAS_MAXIMAS = 24, RECARGO_MINIMO = 4, RECARGO_MAXIMO = 10,
                HORAS_MINIMAS_RECARGO = 2, HORAS_MAXIMAS_RECARGO = 8;
        final double AUMENTO_SEGURO_BICI = 0.20;
        String nombre;
        int horasAlquler;
        Scanner sc = new Scanner(System.in);

        System.out.print("Cliente: ");
        nombre = sc.nextLine();

        System.out.print("Tipo (U/M/E): ");
        char tipo = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Horas: ");
        horasAlquler = sc.nextInt();

        System.out.print("Seguro (S/N): ");
        char seguro = Character.toUpperCase(sc.next().charAt(0));

        double tarifaBase = switch (tipo) {
            case 'U' -> U;
            case 'M' -> M;
            case 'E' -> E;
            default -> -1;
        };

        if (tarifaBase == -1) {
            System.out.println("Tipo no válido");
            System.exit(0);
        }

        if (horasAlquler < HORAS_MINIMAS || horasAlquler > HORAS_MAXIMAS) {
            System.out.println("Duración no válida");
            System.exit(0);
        }

        double recargo;
        if (horasAlquler <= HORAS_MINIMAS_RECARGO) {
            recargo = 0;
        } else if (horasAlquler <= HORAS_MAXIMAS_RECARGO) {
            recargo = RECARGO_MINIMO;
        } else {
            recargo = RECARGO_MAXIMO;
        }

        double baseConRecargo = tarifaBase + recargo;

        double seguroBici;
        if (seguro == 'S') {
            seguroBici = baseConRecargo * AUMENTO_SEGURO_BICI;
        } else {
            seguroBici = 0;
        }

        double total = baseConRecargo + seguroBici;

        System.out.println("Alquiler para " + nombre + " (tipo " + tipo + ")");
        System.out.printf("%-16s%8d h%n", "Horas", horasAlquler);
        System.out.printf("%-16s%8.2f €%n", "Tarifa base", tarifaBase);
        System.out.printf("%-16s%8.2f €%n", "Recargo horas", recargo);
        System.out.printf("%-16s%8.2f €%n", "Seguro", seguroBici);
        System.out.printf("%-16s%8.2f €%n", "TOTAL", total);
    }
}
