import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        boolean repetirMenu = true;

        Envio envio = null; // Para guardar el último envío registrado

        do {
            // Menú
            System.out.println("\nAplicación de PaqueteMetes version 1.0");
            System.out.println("1. Registrar Envío");
            System.out.println("2. Ver informe de Envío");
            System.out.println("X. Salir");
            System.out.print("Opción: ");
            String opcion = teclado.nextLine();

            switch (opcion.toUpperCase()) {
                case "1":
                    // Registrar Envío
                    try {
                        System.out.println("\nRegistro de Envío");
                        System.out.print("\tNúmero: ");
                        String numero = teclado.nextLine();

                        System.out.print("\tPrecio: ");
                        Float precio = Float.valueOf(teclado.nextLine());

                        envio = new Envio();
                        envio.numero = numero;
                        envio.precio = precio;

                        System.out.println("Registro OK");
                    } catch (Exception e) {
                        System.out.println("Registro KO");
                    }
                    break;

                case "2":
                    // Ver informe
                    if (envio == null) {
                        System.out.println("No hay envíos registrados.");
                    } else {
                        System.out.println("\nInforme de Envío:");
                        System.out.println("\tNúmero: " + envio.numero);
                        System.out.println("\tPrecio: " + envio.precio);
                    }
                    break;

                case "X":
                    repetirMenu = false;
                    break;

                default:
                    System.out.println("Opción desconocida.");
            }

        } while (repetirMenu);

        teclado.close();
        System.out.println("Fin del programa. Espero volver a verle pronto.");
    }
}

class Envio {
    public String numero;
    public Float precio;
}