import java.util.Scanner;

public class Programa {

    // Scanner global
    static Scanner sc = new Scanner(System.in);
    static Envio[] envios = new Envio[50];
    static Integer iEnvios = 0;

    public static void main(String[] args) {

        boolean repetirMenu = true;

        do {
            String opcion = verMenu();   // verMenu ahora devuelve la opción

            switch (opcion) {
                case "1":
                    registrarEnvio();
                    break;

                case "2":
                    System.out.println("Mostrando informe...\n");
                    verinforme();
                    break;

                case "X":
                case "x":
                    repetirMenu = false;
                    break;

                default:
                    System.out.println("Opción desconocida\n");
            }

        } while (repetirMenu);

        // Esto se ejecuta solo cuando se sale del menú
        sc.close();
        System.out.println("Fin del programa. Espero volver a verle pronto.");
    }

    public static void verinforme(){
        System.out.println("\nINFORME DE ENVIOS");
        for(int i = 0; i < iEnvios; i++){
        System.out.println("\t" + (i + 1) + ". " + envios[i].numero + ":\t" + envios[i].precio + " €");
        }
        System.out.println("----------------");
        System.out.println("TOTAL: \t35.89");
    }
    // verMenu debe devolver la opción
    public static String verMenu() {
        System.out.println("APLICACION DE PAQUETERÍA version 1.0");
        System.out.println("1. Registrar envío");
        System.out.println("2. Ver informe de envíos");
        System.out.println("x. Salir");
        System.out.print("Opción: ");
        return sc.nextLine();  // Devuelve lo que el usuario escribió
    }

    public static void registrarEnvio() {
        while(true){
        try {
            System.out.println("\nRegistro de Envío");
            System.out.print("\tNúmero: ");
            String numero = sc.nextLine();

            if (numero.equals(""))
                break;
            System.out.print("\tPrecio: ");
            float precio = Float.parseFloat(sc.nextLine());

            Envio envio = new Envio();
            envio.numero = numero;
            envio.precio = precio;
            envios[iEnvios++] = envio;

            System.out.println("Registro OK\n");
        } catch (Exception excepcion) {
            System.out.println("Registro KO\n");
        }
    }
    }
}