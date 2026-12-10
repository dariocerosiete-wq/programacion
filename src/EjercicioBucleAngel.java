import java.util.Scanner;

/*
un programa que nos pregunte el numero de alumnos de una clase una vez dado el numero de alumnos,
que nos pregunte el nombre y la nota de tres materias, entornos, programacion BD, de cada alumno su nota media y
de la clase completa
 */

public class EjercicioBucleAngel {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int NUMALUMNOS = 3;
        String nombre;
        int numMaterias;
        double acumMedia = 0, acumSuperMedia = 0, nota;

        do {
            System.out.print("¿Cuántas materias tiene?: ");
            numMaterias = sc.nextInt();
            if (numMaterias <= 0) {
                System.out.println("Oye que eso no se puede, para.");
            }
        }while (numMaterias <= 0);


        for (int i = 0; i < NUMALUMNOS; i++) {

            System.out.print("Nombre Alumno: ");
            sc.nextLine();
            nombre = sc.nextLine();

            for (int j = 0; j < numMaterias; j++) {


                do {
                    System.out.print("Introduce la siguiente nota: ");
                    nota = sc.nextDouble();
                    if (nota < 0 || nota > 10) {
                        System.out.println("Oye que no se puede");
                    }
                } while (nota < 0 || nota > 10);
                acumMedia = acumMedia + nota;
            }
            acumMedia = acumMedia / numMaterias;
            System.out.println("Alumno: " + nombre + " Nota media: " + acumMedia);
            System.out.println();
            acumSuperMedia = (acumMedia + acumSuperMedia);
            acumMedia = 0;
        }
        acumSuperMedia = acumSuperMedia / NUMALUMNOS;
        System.out.printf("Se han registrado %d notas para cada 1 de los %d alumnos. La nota media de todos ellos es %.2f", numMaterias, NUMALUMNOS, acumSuperMedia);

    }
}

