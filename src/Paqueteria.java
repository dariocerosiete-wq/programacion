import java.util.Scanner;

/* Autor: Dario Romero Romero */

/* Mi codigo lo que hace es preguntar al usuario los datos necesarios con el scanner y ponemos, sc.nextLine(); para que leea el nombre si no
 * da un salto de linea, y mi codigo pasamos los numeros a los precios con un switch, despues hacemos las validaciones para ver si la zona es correcta
 * y los pesos si son correctos, despues calculamos la tarifa del envio y ver en que tramo es, despues hacemos el recargo urgente
 * con una condicion y si pone que S, asignamos el recargo y si no entonces es 0, y despues hacemos los calculos del subtotal, iva, y el total
 * que es el subtotal + el iva, ponemos el ticket bien alineada, y ponemos el sc.close, para consumir
 * menos memoria y las contasntes por si cambia el programa y sea mucho mas sencillo */

public class Paqueteria {
    public static void main(String[] args) {

        //Declarando constantes y variables, aparte del scanner para introducir los datos
        final double SUPLEMENTO_PROVINCIA_CADIZ = 0.00;
        final double SUPLEMENTO_RESTO_DE_LA_PENINSULA = 3.20;
        final double SUPLEMENTO_BALEARES = 9.40;
        final double PRECIO_BASE_LIGERO = 4.90;
        final double PRECIO_BASE_MEDIO = 7.90;
        final double PRECIO_BASE_PESADO = 13.90;
        final double RECARGO_URGENTE = 6.30;
        final double SIN_RECARGO_URGENTE = 0.00;
        final double IVA = 0.21;

        final int OPCION_NO_VALIDA = -1;
        final int PESO_MAXIMO_LIGERO = 1000;
        final int PESO_MAXIMO_MEDIO = 5000;
        final int PESO_MINIMO = 0;
        final int PESO_MAXIMO = 20000;

        String nombreDestinatario;

        int pesoPaquete;

        Scanner sc = new Scanner(System.in);


        System.out.print("Peso del paquete en gramos: ");
        pesoPaquete = sc.nextInt();

        System.out.print("Zona de destino (1-3): ");
        int zonaDestino = sc.nextInt();

        System.out.print("Envio urgente (S/N): ");
        char envioUrgente = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Nombre completo de quien lo recibe: ");
        sc.nextLine();
        nombreDestinatario = sc.nextLine().toUpperCase();

        //Pasando la zona de numero a double para sacar el precio del suplemento del paquete
        double suplemento = switch (zonaDestino) {
            case 1 -> SUPLEMENTO_PROVINCIA_CADIZ;
            case 2 -> SUPLEMENTO_RESTO_DE_LA_PENINSULA;
            case 3 -> SUPLEMENTO_BALEARES;
            default -> OPCION_NO_VALIDA;
        };

        //Para validar la zona a ver si es correcta o no

        if (suplemento == OPCION_NO_VALIDA) {
            System.out.println("ERROR: zona no valida");
            System.exit(0);
        }

        //Para validar el peso a ver si os correcta o no

        if (pesoPaquete <= PESO_MINIMO || pesoPaquete > PESO_MAXIMO) {
            System.out.println("ERROR: peso no valido");
            System.exit(0);
        }

        //Poniendo el precio de la tarifa segun el peso del paquete

        double tarifaBase;

        if (pesoPaquete <= PESO_MAXIMO_LIGERO) {
            tarifaBase = PRECIO_BASE_LIGERO;
        } else if (pesoPaquete <= PESO_MAXIMO_MEDIO) {
            tarifaBase = PRECIO_BASE_MEDIO;
        } else {
            tarifaBase = PRECIO_BASE_PESADO;
        }

        //Validando si el envio es urgente si o no y si el envio es correcto aumenta el recargo y si no no recargamos nada
        double recargoUrgente;
        if (envioUrgente == 'S') {
            recargoUrgente = RECARGO_URGENTE;
        } else {
            recargoUrgente = SIN_RECARGO_URGENTE;
        }

        //Haciendo el calculo del subtotal que es la tarifa base (depende del peso) + suplemento (depende de que zona) + recargoUrgente (depende si ha puesto si o no)
        double subtotal = (tarifaBase + suplemento + recargoUrgente);

        double iva = subtotal * IVA;

        double total = subtotal + iva;

        //Imprimiendo el ticket de resultado con un formato printf para ponerlo bonito, depende de que tipo sea la variable es una cosa o otra
        System.out.printf("----------- TICKET -----------%n");
        System.out.printf("%-18s%8s %n", "Destinatario:", nombreDestinatario);
        System.out.printf("%-18s%8d g%n", "Peso:", pesoPaquete);
        System.out.printf("%-18s%8d %n", "Zona:", zonaDestino);
        System.out.printf("%-18s%8.2f EUR%n", "Tarifa base:", tarifaBase);
        System.out.printf("%-18s%8.2f EUR%n", "Suplemento zona:", suplemento);
        System.out.printf("%-18s%8.2f EUR%n", "Recargo urgente:", recargoUrgente);
        System.out.printf("%-18s%8.2f EUR%n", "IVA (%21):", iva);
        System.out.printf("%-18s%8.2f EUR%n", "TOTAL:", total);

        sc.close();
    }
}
