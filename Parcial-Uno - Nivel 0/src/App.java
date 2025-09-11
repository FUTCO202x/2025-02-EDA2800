//john vega
//bryan tuñon
//jorge ordoñez
import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        // Solo se debe usar este vector
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        Scanner scanner = new Scanner(System.in);
        int opcion;
        String input;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener la información de la cuenta por el número de la cuenta");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "1":
                    System.out.println("Cuentas de Ahorro:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro) {
                            System.out.println(cuenta);
                        }
                    }
                    break;
                case "2":
                    System.out.println("Cuentas Corriente:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente) {
                            System.out.println(cuenta);
                        }
                    }
                    break;
                case "3":
                    System.out.print("Ingrese número de cuenta: ");
                    String numAhorro = scanner.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniAhorro = Long.parseLong(scanner.nextLine());
                    System.out.print("Ingrese saldo actual: ");
                    double saldoAhorro = Double.parseDouble(scanner.nextLine());
                    System.out.print("Ingrese fecha de creación: ");
                    String fechaCreacion = scanner.nextLine();
                    Ahorro nuevaAhorro = new Ahorro(numAhorro, dniAhorro, saldoAhorro, fechaCreacion);
                    cuentas.add(nuevaAhorro);
                    System.out.println("Cuenta de Ahorro creada.");
                    break;
                case "4":
                    System.out.print("Ingrese número de cuenta: ");
                    String numCorriente = scanner.nextLine();
                    System.out.print("Ingrese DNI del cliente: ");
                    long dniCorriente = Long.parseLong(scanner.nextLine());
                    System.out.print("Ingrese saldo actual: ");
                    double saldoCorriente = Double.parseDouble(scanner.nextLine());
                    System.out.print("Ingrese impuesto: ");
                    double impuesto = Double.parseDouble(scanner.nextLine());
                    Corriente nuevaCorriente = new Corriente(numCorriente, dniCorriente, saldoCorriente, impuesto);
                    cuentas.add(nuevaCorriente);
                    System.out.println("Cuenta Corriente creada.");
                    break;
                case "5":
                    System.out.print("Ingrese número de cuenta a buscar: ");
                    String numBuscar = scanner.nextLine();
                    boolean encontrada = false;
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta.getNumeroCuenta().equals(numBuscar)) {
                            System.out.println("Información de la cuenta:");
                            System.out.println(cuenta);
                            encontrada = true;
                            break;
                        }
                    }
                    if (!encontrada) {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;
                case "6":
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (!input.equals("0"));

        scanner.close();
    }
}