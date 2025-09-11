// estudiantes: juan david reyes mena // 

import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        Scanner scanner = new Scanner(System.in);
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== Menú =====");
            System.out.println("a. Listar todas las cuentas Ahorro");
            System.out.println("b. Listar todas las cuentas Corriente");
            System.out.println("c. Crear cuenta de Ahorro");
            System.out.println("d. Crear cuenta Corriente");
            System.out.println("e. Obtener información de cuenta por número");
            System.out.println("f. Salir");
            System.out.print("Elige una opción: ");

            String opcion = scanner.nextLine().trim().toLowerCase();

            switch (opcion) {
                case "a":
                    System.out.println("\n-- Cuentas de Ahorro --");
                    boolean foundAhorro = false;
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                            foundAhorro = true;
                        }
                    }
                    if (!foundAhorro) System.out.println("No hay cuentas de ahorro.");
                    break;

                case "b":
                    System.out.println("\n-- Cuentas Corriente --");
                    boolean foundCorriente = false;
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                            foundCorriente = true;
                        }
                    }
                    if (!foundCorriente) System.out.println("No hay cuentas corrientes.");
                    break;

                case "c":
                    try {
                        System.out.print("Número de cuenta: ");
                        String numA = scanner.nextLine().trim();

                        System.out.print("DNI Cliente: ");
                        long dniA = Long.parseLong(scanner.nextLine().trim());

                        System.out.print("Saldo inicial: ");
                        double saldoA = Double.parseDouble(scanner.nextLine().trim());

                        System.out.print("Fecha de creación (yyyy-MM-dd): ");
                        String fecha = scanner.nextLine().trim();

                        Ahorro nuevaAhorro = new Ahorro(numA, dniA, saldoA, fecha);
                        serviceCuenta.crearCuenta(nuevaAhorro);
                        System.out.println("Cuenta de ahorro creada con éxito.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingreso inválido para DNI o saldo.");
                    }
                    break;

                case "d":
                    try {
                        System.out.print("Número de cuenta: ");
                        String numC = scanner.nextLine().trim();

                        System.out.print("DNI Cliente: ");
                        long dniC = Long.parseLong(scanner.nextLine().trim());

                        System.out.print("Saldo inicial: ");
                        double saldoC = Double.parseDouble(scanner.nextLine().trim());

                        System.out.print("Impuesto: ");
                        double impuesto = Double.parseDouble(scanner.nextLine().trim());

                        Corriente nuevaCorriente = new Corriente(numC, dniC, saldoC, impuesto);
                        serviceCuenta.crearCuenta(nuevaCorriente);
                        System.out.println("Cuenta corriente creada con éxito.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingreso inválido para DNI, saldo o impuesto.");
                    }
                    break;

                case "e":
                    System.out.print("Ingrese número de cuenta: ");
                    String numBuscar = scanner.nextLine().trim();
                    Cuenta cuenta = serviceCuenta.obtenernumeroCuenta(numBuscar);
                    if (cuenta != null) {
                        System.out.println("\n-- Información de la cuenta --");
                        System.out.println(cuenta);
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;

                case "f":
                    salir = true;
                    System.out.println("Saliendo... ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion no valida, por favor intentete nuevamente");
            }
        }
        scanner.close();
    }
}
