/*
MENU
        1. PASA EL SIGUIENTE EN LA LISTA
        2. LLEGA UNA NUEVA PERSONA
        3. MUESTRA LA LISTA DE ESPERA
        4. ENTRA ALGUIEN DE URGENCIA
        5. SALIR
    CONSULTA CON 10 SILLAS (ARRAY DE 10), QUEREMOS ATENDER POR ORDEN DE LLEGADA, CUANDO ENTRA UNA PERSONA EN LA LISTA, POR ORDEN DE LLEGADA
    SI PASA A LA SALA SALE DE LA LISTA Y AVANZAN TODOS.
    SI LLEGA DE URGENCIAS SE EMPUJA HACIA ABAJO.
    CONSULTA D UN MEDICO (LISTA D ESPERA)
 */

package CONSULTA_ONDOTOLOGIA_DARIO;
import java.util.Scanner;

public class EjercicioConsulta {
    public static void main(String[] args) {

        final int SILLAS_MAXIMAS = 10;
        int opcion;
        String[] pacientes = new String[SILLAS_MAXIMAS];
        String consulta = null;
        int numeroPacientes = 0, pacientesConsulta = 0;
        Scanner sc = new Scanner(System.in);


        do {
            System.out.println("====== \uD83E\uDDB7 MENÚ DE ODONTOLOGIA \uD83E\uDDB7 =====");
            System.out.println("1. LLEGA UN NUEVO PACIENTE");
            System.out.println("2. VER LISTA DE PACIENTES");
            System.out.println("3. RECIBIR SIGUIENTE PACIENTE");
            System.out.println("4. LLEGA UNA URGENCIA (se atiende con prioridad relativa)");
            System.out.println("0. SALIR");
            System.out.println("================================");

            System.out.print("Seleccione una de las opciones: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    if (numeroPacientes < 10) {
                        System.out.print("Introduce el paciente: ");
                        pacientes[numeroPacientes++] = sc.nextLine();
                    } else {
                        System.out.println("Sala de espera llena espere carajo impaciente");
                    }
                    break;

                case 2:
                    System.out.println("Lista de consulta: " + consulta);
                    System.out.println("Lista espera: ");
                    for (int i = 0; i < pacientes.length; i++) {
                        System.out.println((i + 1) + " " + pacientes[i]);
                    }
                    break;
                case 3:
                    for (int i = 0; i < pacientes.length; i++) {
                        consulta = pacientes[pacientesConsulta];
                        pacientes [i] = pacientes[i+1];
                        pacientes[pacientesConsulta] = null;
                    }
                    break;
                case 4:
                    break;
                case 0:
                    System.out.println("Saliendo del programa....");
                    System.out.println("Has salido del programa");
                    break;
                default:
                    System.out.println("Elige una opcion del 0-4");
                    System.exit(0);
            }

        } while (opcion != 0);
    }
}
