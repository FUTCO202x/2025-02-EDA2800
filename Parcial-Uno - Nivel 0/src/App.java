import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import java.util.List;
import java.util.Scanner;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ServiceCuenta serviceCuenta = new ServiceCuenta();

        // ✅ Solo usamos esta lista
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ DE CUENTAS ===");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Cuentas Ahorro ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- Cuentas Corriente ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Número de cuenta: ");
                        String numero = scanner.nextLine();

                        System.out.print("DNI: ");
                        int dni = Integer.parseInt(scanner.nextLine());

                        System.out.print("Saldo inicial: ");
                        double saldo = Double.parseDouble(scanner.nextLine());

                        System.out.print("Fecha vencimiento (yyyy-MM-dd): ");
                        String fecha = scanner.nextLine();

                        Ahorro nuevaAhorro = new Ahorro(numero, dni, saldo, fecha);
                        serviceCuenta.crearCuenta(nuevaAhorro);
                        System.out.println(" Cuenta Ahorro creada.");
                    } catch (Exception e) {
                        System.out.println(" Error al crear cuenta: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Número de cuenta: ");
                        String numero = scanner.nextLine();

                        System.out.print("DNI: ");
                        int dni = Integer.parseInt(scanner.nextLine());

                        System.out.print("Saldo inicial: ");
                        double saldo = Double.parseDouble(scanner.nextLine());

                        System.out.print("Tasa de interés (ej. 0.3): ");
                        double tasa = Double.parseDouble(scanner.nextLine());

                        Corriente nuevaCorriente = new Corriente(numero, dni, saldo, tasa);
                        serviceCuenta.crearCuenta(nuevaCorriente);
                        System.out.println(" Cuenta Corriente creada.");
                    } catch (Exception e) {
                        System.out.println(" Error al crear cuenta: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Ingrese número de cuenta a buscar: ");
                    String numeroBuscar = scanner.nextLine();
                    Cuenta cuenta = serviceCuenta.obtenernumeroCuenta(numeroBuscar);
                    if (cuenta != null) {
                        System.out.println(" Cuenta encontrada:");
                        System.out.println(cuenta);
                    } else {
                        System.out.println(" Cuenta no encontrada.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 6);

        scanner.close();
    }
}

//Integrantes
// Duban Ernesto Colón Garcia
// Camilo Andrés Guerrero Acosta
// Yerenis Alberto Acevedo Valdelamar.
