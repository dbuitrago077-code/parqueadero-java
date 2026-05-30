import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    
    static String[][] parqueadero = new String[5][5];

    static String[] placas = new String[25];
    static String[] tipos = new String[25];

    static int totalVehiculos = 0;

    public static void main(String[] args) {

        inicializarParqueadero();

        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    registrarVehiculo();
                    break;
                case 2:
                    mostrarMapa();
                    break;
                case 3:
                    consultarEspacios();
                    break;
                case 4:
                    contarVehiculosPorTipo();
                    break;
                case 5:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

  
    public static void inicializarParqueadero() {
        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {
                parqueadero[i][j] = "L";
            }
        }
    }

    public static void mostrarMenu() {
        System.out.println("\n=== PARQUEADERO ===");
        System.out.println("1. Registrar vehículo y asignar espacio");
        System.out.println("2. Mostrar mapa del parqueadero");
        System.out.println("3. Consultar espacios libres y ocupados");
        System.out.println("4. Contar vehículos por tipo");
        System.out.println("5. Salir");
        System.out.print("Seleccione: ");
    }

    
    public static void registrarVehiculo() {

        if (totalVehiculos >= 25) {
            System.out.println("El parqueadero está lleno.");
            return;
        }

        sc.nextLine();

        System.out.print("Ingrese placa: ");
        String placa = sc.nextLine();

        System.out.print("Tipo de vehículo (A=Automóvil / M=Motocicleta): ");
        String tipo = sc.nextLine().toUpperCase();

        if (!tipo.equals("A") && !tipo.equals("M")) {
            System.out.println("Tipo inválido.");
            return;
        }

        System.out.print("Fila (0-4): ");
        int fila = sc.nextInt();

        System.out.print("Columna (0-4): ");
        int columna = sc.nextInt();

        if (fila < 0 || fila > 4 || columna < 0 || columna > 4) {
            System.out.println("Posición inválida.");
            return;
        }

        if (!parqueadero[fila][columna].equals("L")) {
            System.out.println("Espacio ocupado.");
            return;
        }

        parqueadero[fila][columna] = tipo;

        placas[totalVehiculos] = placa;
        tipos[totalVehiculos] = tipo;

        totalVehiculos++;

        System.out.println("Vehículo registrado correctamente.");
    }

    
    public static void mostrarMapa() {

        System.out.println("\nMAPA DEL PARQUEADERO");

        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {
                System.out.print("[" + parqueadero[i][j] + "] ");
            }
            System.out.println();
        }
    }

    public static void consultarEspacios() {

        int libres = 0;
        int ocupados = 0;

        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {

                if (parqueadero[i][j].equals("L")) {
                    libres++;
                } else {
                    ocupados++;
                }

            }
        }

        System.out.println("Espacios libres: " + libres);
        System.out.println("Espacios ocupados: " + ocupados);
    }

    
    public static void contarVehiculosPorTipo() {

        int automoviles = 0;
        int motos = 0;

        for (int i = 0; i < totalVehiculos; i++) {

            if (tipos[i].equals("A")) {
                automoviles++;
            }

            if (tipos[i].equals("M")) {
                motos++;
            }
        }

        System.out.println("Automóviles registrados: " + automoviles);
        System.out.println("Motocicletas registradas: " + motos);
        System.out.println("Total vehículos: " + totalVehiculos);
    }
}