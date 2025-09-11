
import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta();

        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener la información de una cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n--- Cuentas de Ahorro ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                }
                case 2 -> {
                    System.out.println("\n--- Cuentas Corriente ---");
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                }
                case 3 -> {
                    System.out.println("\n--- Crear Cuenta de Ahorro ---");
                    System.out.print("Número de cuenta: ");
                    String numeroCuenta = sc.nextLine();
                    System.out.print("ID cliente: ");
                    int idCliente = sc.nextInt();
                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();
                    sc.nextLine(); 
                    System.out.print("Fecha apertura (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();

                    cuentas.add(new Ahorro(numeroCuenta, idCliente, saldo, fecha));
                    System.out.println("Cuenta de ahorro creada con éxito.");
                }
                case 4 -> {
                    System.out.println("\n--- Crear Cuenta Corriente ---");
                    System.out.print("Número de cuenta: ");
                    String numeroCuenta = sc.nextLine();
                    System.out.print("ID cliente: ");
                    int idCliente = sc.nextInt();
                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();
                    System.out.print("Tasa de interés: ");
                    double tasa = sc.nextDouble();

                    cuentas.add(new Corriente(numeroCuenta, idCliente, saldo, tasa));
                    System.out.println("Cuenta corriente creada con éxito.");
                }
                case 5 -> {
                    System.out.println("\n--- Buscar Cuenta ---");
                    System.out.print("Ingrese el número de cuenta: ");
                    String numero = sc.nextLine();

                    boolean encontrada = false;
                    for (Cuenta c : cuentas) {
                        if (c.getNumeroCuenta().equals(numero)) {
                            System.out.println("Información: " + c);
                            encontrada = true;
                            break;
                        }
                    }
                    if (!encontrada) {
                        System.out.println("No se encontró la cuenta.");
                    }
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida, intente de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }
}

// Integrantes: Jomar Hernandez ; Martha Jimenez ; Angel Peñaranda.


