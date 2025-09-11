import java.util.List;
import java.util.Scanner;



import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n MENÚ PRINCIPAL");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Buscar cuenta por número");
            System.out.println("0. Salir");
            System.out.print(" Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1 -> {
                    System.out.println("\n Cuentas de Ahorro:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Ahorro ahorro) {
                            System.out.println("Cuenta: " + ahorro.getNumeroCuenta() +
                                    " | DNI: " + ahorro.getDniCliente() +
                                    " | Saldo: $" + ahorro.getSaldoActual() +
                                    " | Fecha: " + ahorro.getFechaCreacion());
                        }
                    }
                }

                case 2 -> {
                    System.out.println("\n Cuentas Corriente:");
                    for (Cuenta cuenta : cuentas) {
                        if (cuenta instanceof Corriente corriente) {
                            System.out.println("Cuenta: " + corriente.getNumeroCuenta() +
                                    " | DNI: " + corriente.getDniCliente() +
                                    " | Saldo: $" + corriente.getSaldoActual() +
                                    " | Impuesto: " + corriente.getImpuesto());
                        }
                    }
                }

                case 3 -> {
                    System.out.println("\n Crear cuenta de Ahorro:");
                    System.out.print("Número de cuenta: ");
                    String numero = sc.nextLine();
                    System.out.print("DNI del cliente: ");
                    long dni = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();
                    sc.nextLine(); 
                    System.out.print("Fecha de creación (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();

                    Ahorro nuevaAhorro = new Ahorro(numero, dni, saldo, fecha);
                    serviceCuenta.crearCuenta(nuevaAhorro);
                    System.out.println(" Cuenta de ahorro creada exitosamente.");
                }

                case 4 -> {
                    System.out.println("\n Crear cuenta Corriente:");
                    System.out.print("Número de cuenta: ");
                    String numero = sc.nextLine();
                    System.out.print("DNI del cliente: ");
                    long dni = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = sc.nextDouble();
                    sc.nextLine();

                    Corriente nuevaCorriente = new Corriente(numero, dni, saldo, impuesto);
                    serviceCuenta.crearCuenta(nuevaCorriente);
                    System.out.println(" Cuenta corriente creada exitosamente.");
                }

                case 5 -> {
                    System.out.print("\n Ingresa el número de cuenta a buscar: ");
                    String numero = sc.nextLine();
                    Cuenta cuenta = serviceCuenta.obtenernumeroCuenta(numero);

                    if (cuenta != null) {
                        System.out.println(" Cuenta encontrada:");
                        System.out.println("Número: " + cuenta.getNumeroCuenta());
                        System.out.println("DNI: " + cuenta.getDniCliente());
                        System.out.println("Saldo:" + cuenta.getSaldoActual());

                        if (cuenta instanceof Ahorro ahorro) {
                            System.out.println("Tipo: Ahorro");
                            System.out.println("Fecha de creación: " + ahorro.getFechaCreacion());
                        } else if (cuenta instanceof Corriente corriente) {
                            System.out.println("Tipo: Corriente");
                            System.out.println("Impuesto: " + corriente.getImpuesto());
                        }
                    } else {
                        System.out.println(" Cuenta no encontrada.");
                    }
                }

                case 0 -> System.out.println(" ¡Gracias por usar el sistema!");
                default -> System.out.println(" Opción inválida. Intenta nuevamente.");
            }

        } while (opcion != 0);

        sc.close();
    }

}
// Libardo Villero , Keiner Tetay, JeanPaul Perez

