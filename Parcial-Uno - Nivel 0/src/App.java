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
            System.out.println("*** MENÚ PRINCIPAL ***");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener información de la cuenta por número de la cuenta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            // ...existing code...
switch (opcion) {
    case 1:
        // Listar todas las cuentas Ahorro
        for (Cuenta c : cuentas) {
            if (c instanceof Ahorro) {
                System.out.println(c);
            }
        }
        break;
    case 2:
        // Listar todas las cuentas Corriente
        for (Cuenta c : cuentas) {
            if (c instanceof Corriente) {
                System.out.println(c);
            }
        }
        break;
    case 3:
        // Crear cuenta de Ahorro (pide datos al usuario)
        System.out.print("Número de cuenta: ");
        String numAhorro = sc.nextLine();
        System.out.print("DNI cliente: ");
        long dniAhorro = sc.nextLong();
        System.out.print("Saldo inicial: ");
        double saldoAhorro = sc.nextDouble();
        sc.nextLine();
        System.out.print("Fecha de creación: ");
        String fecha = sc.nextLine();
        cuentas.add(new Ahorro(numAhorro, dniAhorro, saldoAhorro, fecha));
        System.out.println("Cuenta de Ahorro creada.");
        break;
    case 4:
        // Crear cuenta Corriente (pide datos al usuario)
        System.out.print("Número de cuenta: ");
        String numCorriente = sc.nextLine();
        System.out.print("DNI cliente: ");
        long dniCorriente = sc.nextLong();
        System.out.print("Saldo inicial: ");
        double saldoCorriente = sc.nextDouble();
        System.out.print("Impuesto: ");
        double impuesto = sc.nextDouble();
        sc.nextLine();
        cuentas.add(new Corriente(numCorriente, dniCorriente, saldoCorriente, impuesto));
        System.out.println("Cuenta Corriente creada.");
        break;
    case 5:
        // Obtener información de la cuenta por número
        System.out.print("Ingrese el número de cuenta: ");
        String numero = sc.nextLine();
        boolean encontrada = false;
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equals(numero)) {
                System.out.println(c);
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            System.out.println("Cuenta no encontrada.");
        }
        break;
    case 0:
        System.out.println("¡Hasta luego!");
        break;
    default:
        System.out.println("Opción inválida.");
        break;
    }
}
    }
    

























