
import java.util.Scanner;
import service.ServiceCuenta;
import domain.Cuenta;
import domain.Ahorro;
import domain.Corriente;
// # Juan cañate miranda --- Luis eduardo reyes simarra -- estructura de datos 2800 

public class App {
    public static void main(String[] args) {
        ServiceCuenta service = new ServiceCuenta();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("----- MENÚ -----");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    for (Cuenta c : service.obtenerCuentas()) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;
                case 2:
                    for (Cuenta c : service.obtenerCuentas()) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Número de cuenta: ");
                    String numAhorro = scanner.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniAhorro = scanner.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoAhorro = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Fecha creación (YYYY-MM-DD): ");
                    String fecha = scanner.nextLine();
                    service.crearCuenta(new Ahorro(numAhorro, dniAhorro, saldoAhorro, fecha));
                    System.out.println("Cuenta de ahorro creada.");
                    break;
                case 4:
                    System.out.print("Número de cuenta: ");
                    String numCorriente = scanner.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniCorriente = scanner.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoCorriente = scanner.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = scanner.nextDouble();
                    scanner.nextLine();
                    service.crearCuenta(new Corriente(numCorriente, dniCorriente, saldoCorriente, impuesto));
                    System.out.println("Cuenta corriente creada.");
                    break;
                case 5:
                    System.out.print("Ingrese el número de cuenta: ");
                    String buscar = scanner.nextLine();
                    Cuenta cuenta = service.obtenernumeroCuenta(buscar);
                    if (cuenta != null) {
                        System.out.println(cuenta);
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}