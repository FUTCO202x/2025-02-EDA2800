import domain.*;
import java.util.List;
import java.util.Scanner;
import service.ServiceCuenta;

public class App {

    public static void main(String[] args) throws Exception {

        //eduard tordecilla
        //angi torres
        //alejandra bermudez
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();

        System.out.println("menu");
        System.out.println("1. Listar todas las cuentas Ahorro");
        System.out.println("2. Listar todas las cuentas Corriente");
        System.out.println("3. Crear cuenta de ahorro");
        System.out.println("4. Crear cuenta corriente");
        System.out.println("5. Obtener la información de la cuenta por el numero de la cuenta");
        System.out.println("6. Salir");

        Scanner scanner = new Scanner(System.in);

        boolean continuar = true;
        while (continuar) {
            System.out.print("Seleccione una opción: ");
            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intente de nuevo.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    boolean hayAhorro = false;
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro) {
                            System.out.println("Numero: " + cuenta.getNumeroCuenta() + " | Saldo: $" + cuenta.getSaldoActual());
                            hayAhorro = true;
                        }
                    }
                    if (!hayAhorro) {
                        System.out.println("No hay cuentas de ahorro registradas.");
                    }
                }
                case 2 -> {
                    boolean hayCorriente = false;
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente) {
                            System.out.println("Numero: " + cuenta.getNumeroCuenta() + " | Saldo: $" + cuenta.getSaldoActual());
                            hayCorriente = true;
                        }
                    }
                    if (!hayCorriente) {
                        System.out.println("No hay cuentas corrientes registradas.");
                    }
                }
                case 3 -> {
                    System.out.print("Digite el numero de cuenta: ");
                    String numero = scanner.nextLine();
                    System.out.print("Digite la identificacion: ");
                    long id = Long.parseLong(scanner.nextLine());
                    System.out.print("Digite el saldo actual: ");
                    double saldo = Double.parseDouble(scanner.nextLine());
                    System.out.print("Fecha de creacion: ");
                    String fecha = scanner.nextLine();
                    Ahorro nuevacuentaaAhorro = new Ahorro(numero, id, saldo, fecha);
                    serviceCuenta.crearCuenta(nuevacuentaaAhorro);
                    cuentas = serviceCuenta.obtenerCuentas(); // Actualiza la lista
                    System.out.println("Cuenta creada exitosamente");
                }
                case 4 -> {
                    System.out.print("Digite el numero de cuenta: ");
                    String numero = scanner.nextLine();
                    System.out.print("Digite la identificacion: ");
                    long id = Long.parseLong(scanner.nextLine());
                    System.out.print("Digite el saldo actual: ");
                    double saldo = Double.parseDouble(scanner.nextLine());
                    System.out.print("Digite el impuesto de la cuenta: ");
                    double impuesto = Double.parseDouble(scanner.nextLine());
                    Corriente nuevacuentaaCorriente = new Corriente(numero, id, saldo, impuesto);
                    serviceCuenta.crearCuenta(nuevacuentaaCorriente);
                    cuentas = serviceCuenta.obtenerCuentas(); // Actualiza la lista
                    System.out.println("Cuenta creada exitosamente");
                }
                case 5 -> {
                    System.out.print("Ingrese el numero de la cuenta a consultar: ");
                    String numeroCuenta = scanner.nextLine();
                    Cuenta cuenta = serviceCuenta.obtenernumeroCuenta(numeroCuenta);
                    if (cuenta != null){
                        System.out.println("numero:" + cuenta.getNumeroCuenta());
                        System.out.println("saldo:" + cuenta.getSaldoActual());
                        System.out.println("dni:" + cuenta.getDniCliente());
                    }
                }
                case 6 -> {
                    continuar = false;
                    System.out.println("Programa terminado.");
                }
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        }

        scanner.close();
    }
}
