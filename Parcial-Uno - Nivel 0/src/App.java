// Hermes Sammyr Serrano Meza
// Luis David Jeronimo Cardeño
// Maria Jose Yepes Viecco

import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        // solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();
        Scanner sc = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    for (Cuenta c : cuentas) {
                        if (c instanceof Ahorro) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    for (Cuenta c : cuentas) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Número de cuenta: ");
                    String numA = sc.nextLine();
                    System.out.print("DNI: ");
                    long dniA = sc.nextLong();
                    System.out.print("Saldo: ");
                    double saldoA = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Fecha de creación: ");
                    String fecha = sc.nextLine();
                    serviceCuenta.crearCuenta(new Ahorro(numA, dniA, saldoA, fecha));
                    System.out.println("Cuenta de Ahorro creada!");
                    break;

                case 4:
                    System.out.print("Número de cuenta: ");
                    String numC = sc.nextLine();
                    System.out.print("DNI: ");
                    long dniC = sc.nextLong();
                    System.out.print("Saldo: ");
                    double saldoC = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double imp = sc.nextDouble();
                    serviceCuenta.crearCuenta(new Corriente(numC, dniC, saldoC, imp));
                    System.out.println("Cuenta Corriente creada!");
                    break;

                case 5:
                    System.out.print("Número de cuenta a buscar: ");
                    String buscar = sc.nextLine();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(buscar);
                    if (encontrada != null) {
                        System.out.println("Cuenta encontrada: " + encontrada);
                    } else {
                        System.out.println("No existe esa cuenta");
                    }
                    break;

                case 0:
                    System.out.println("Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);

        sc.close();
    }
}
