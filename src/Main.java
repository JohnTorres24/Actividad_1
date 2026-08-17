import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Scanner para leer las opciones del usuario
    static Scanner scanner = new Scanner(System.in);

    // Inventario principal
    static ArrayList<Vehiculo> inventario = new ArrayList<>();


    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n=================================");
            System.out.println("       SISTEMA DE INVENTARIO");
            System.out.println("=================================");
            System.out.println("1. Agregar vehiculo");
            System.out.println("2. Listar inventario");
            System.out.println("3. Buscar vehiculo por placa");
            System.out.println("4. Calcular valor total");
            System.out.println("5. Probar metodos de Automovil");
            System.out.println("6. Probar metodos de Motocicleta");
            System.out.println("7. Probar metodos de Camion de Carga");
            System.out.println("8. Salir");
            System.out.println("=================================");

            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    agregarVehiculo();
                    break;

                case 2:
                    listarInventario();
                    break;

                case 3:
                    buscarPorPlaca();
                    break;

                case 4:
                    calcularValorTotal();
                    break;

                case 5:
                    probarAutomovil();
                    break;

                case 6:
                    probarMotocicleta();
                    break;

                case 7:
                    probarCamionCarga();
                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion no valida.");
            }

        } while (opcion != 8);

        scanner.close();
    }


    // AGREGAR VEHICULO
    // ==================================================

    public static void agregarVehiculo() {

        System.out.println("\n=================================");
        System.out.println("       AGREGAR VEHICULO");
        System.out.println("=================================");
        System.out.println("1. Automovil");
        System.out.println("2. Motocicleta");
        System.out.println("3. Camion de carga");
        System.out.println("4. Volver");

        System.out.print("Seleccione el tipo: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        switch (tipo) {

            case 1:

                Automovil automovil = new Automovil(0, "");

                inventario.add(automovil);

                System.out.println("\nAutomovil agregado al inventario.");

                break;


            case 2:

                Motocicleta motocicleta = new Motocicleta();

                inventario.add(motocicleta);

                System.out.println("\nMotocicleta agregada al inventario.");

                break;


            case 3:

                camioncarga camion = new camioncarga();

                inventario.add(camion);

                System.out.println("\nCamion de carga agregado al inventario.");

                break;


            case 4:

                break;


            default:

                System.out.println("\nTipo de vehiculo no valido.");
        }
    }


    // LISTAR INVENTARIO
    // ==================================================

    public static void listarInventario() {

        System.out.println("\n=================================");
        System.out.println("          INVENTARIO");
        System.out.println("=================================");

        if (inventario.isEmpty()) {

            System.out.println("El inventario esta vacio.");

            return;
        }

        for (int i = 0; i < inventario.size(); i++) {

            Vehiculo vehiculo = inventario.get(i);

            System.out.println("\nVehiculo #" + (i + 1));

            System.out.println(vehiculo);
        }
    }


    // BUSCAR POR PLACA
    // ==================================================

    public static void buscarPorPlaca() {

        System.out.println("\n=================================");
        System.out.println("       BUSCAR POR PLACA");
        System.out.println("=================================");

        System.out.print("Ingrese la placa: ");
        String placa = scanner.nextLine();

        boolean encontrado = false;

        for (Vehiculo vehiculo : inventario) {

            if (vehiculo.getPlaca() != null &&
                    vehiculo.getPlaca().equalsIgnoreCase(placa)) {

                System.out.println("\nVehiculo encontrado:");

                System.out.println(vehiculo);

                encontrado = true;

                break;
            }
        }

        if (!encontrado) {

            System.out.println(
                    "\nNo se encontro ningun vehiculo con esa placa."
            );
        }
    }


    // CALCULAR VALOR TOTAL
    // ==================================================

    public static void calcularValorTotal() {

        System.out.println("\n=================================");
        System.out.println("       VALOR TOTAL");
        System.out.println("=================================");

        if (inventario.isEmpty()) {

            System.out.println(
                    "El inventario esta vacio."
            );

            return;
        }

        String total = "hola soy el valor total";

        for (Vehiculo vehiculo : inventario) {

            total += vehiculo.getPrecioBase();
        }

        System.out.println(
                "Valor total del inventario: " + total
        );
    }


    // PROBAR AUTOMOVIL
    // ==================================================

    public static void probarAutomovil() {

        Automovil automovil = new Automovil(0, "");

        System.out.println("\n=================================");
        System.out.println("          AUTOMOVIL");
        System.out.println("=================================");

        System.out.println(
                automovil.getNumeroPuertas()
        );

        automovil.setNumeroPuertas(4);

        System.out.println(
                automovil.getNumeroPuertas()
        );

        System.out.println(
                automovil.getTipoCombustible()
        );

        automovil.setTipoCombustible("hola soy tipo de combustible");

        System.out.println(
                automovil.getTipoCombustible()
        );

        System.out.println(
                automovil
        );
    }


    // PROBAR MOTOCICLETA
    // ==================================================

    public static void probarMotocicleta() {

        Motocicleta motocicleta = new Motocicleta();

        System.out.println("\n=================================");
        System.out.println("        MOTOCICLETA");
        System.out.println("=================================");

        System.out.println(
                motocicleta.getCilindraje()
        );

        motocicleta.setCilindraje(150);

        System.out.println(
                motocicleta.getCilindraje()
        );

        System.out.println(
                motocicleta
        );
    }


    // ==================================================
    // PROBAR CAMION DE CARGA
    // ==================================================

    public static void probarCamionCarga() {

        camioncarga camion = new camioncarga();

        System.out.println("\n=================================");
        System.out.println("       CAMION DE CARGA");
        System.out.println("=================================");

        System.out.println(
                camion
        );

        System.out.println(
                "Precio base: " + camion.getPrecioBase()
        );
    }
}