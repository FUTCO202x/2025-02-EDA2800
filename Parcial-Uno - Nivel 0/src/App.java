import java.util.*;
import domain.*;
import service.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
            Scanner sc = new Scanner(System.in);
            ServiceCuenta serviceCuenta = new ServiceCuenta();


            int opcion = -1;


        while (opcion != 0) {

            System.out.println("""
                Menu
                1. Crear cuenta de ahorro.
                2. Crear cuenta corriente.
                3. obtener información.
                4. listas cuentas de ahorro.
                5. listas cuentas de corriente.
                6. salir. 
                """);

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();


            switch (opcion) {

                case 1:
                    System.out.print("Numero de cuenta: ");
                    String numeroCuenta = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    long dniCliente = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    double saldoActual = sc.nextDouble();
                    sc.nextLine();
                    Ahorro nuevaAhorro = new Ahorro(numeroCuenta, dniCliente, saldoActual);
                    serviceCuenta.crearCuenta(nuevaAhorro);
                    break;

                case 2:
                    System.out.print("Numero de cuenta: ");
                    numeroCuenta = sc.nextLine();
                    System.out.print("DNI cliente: ");
                    dniCliente = sc.nextLong();
                    System.out.print("Saldo inicial: ");
                    saldoActual = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = sc.nextDouble();
                    sc.nextLine();
                    Corriente nuevaCorr = new Corriente(numeroCuenta,  dniCliente, saldoActual, impuesto);
                    serviceCuenta.crearCuenta(nuevaCorr);
                    break;

                case 3:
                    System.out.print("Ingrese número de cuenta: ");
                    String numBuscar = sc.nextLine();
                    Cuenta encontrada = serviceCuenta.obtenernumeroCuenta(numBuscar);
                    if (encontrada != null) {
                        System.out.println("cuenta encontrada: " + encontrada);
                    } else {
                        System.out.println("no existe una cuenta con ese número.");
                    }
                    break;


                case 4:
                    System.out.println("cuentas de ahorro");
                    for (Cuenta e : serviceCuenta.obtenerCuentas()) {
                        if (e instanceof Ahorro) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 5:
                    System.out.println("cuentas corriente");
                    for (Cuenta c : serviceCuenta.obtenerCuentas()) {
                        if (c instanceof Corriente) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 6:
                    System.out.println("saliendo.............................");
                    break;


                default:
                    System.out.println("Opción no valida.");
            }
        }

        sc.close();
    }
}
