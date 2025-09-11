import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        //Nombre del estudiante Emanuel Arroyo Robles

        //Nombre Emanuel Arroyo Robles


        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

        Scanner sc = new Scanner(System.in);


        while (true) {

            System.out.println("-------Menu------");
            System.out.println(" ");
            System.out.println("1.Listar todas las cuentas de ahorro");
            System.out.println("2.listar todas las cuentas corriente");
            System.out.println("3.crear cuenta ahorro");
            System.out.println("4.crear cuenta corriente");
            System.out.println("5.obtener la informacion de la cuenta por el numero de la cuenta");
            System.out.println("6.salir");

            System.out.print("Ingrese una opcion: ");
            int opcion = sc.nextInt();


            if(opcion == 1){
                for(Cuenta c: serviceCuenta.obtenerCuentas()){
                    if(c instanceof Ahorro){
                        System.out.println(c);
                    }
                }
            }else if(opcion == 2){
                for(Cuenta c: serviceCuenta.obtenerCuentas()){
                    if( c instanceof Corriente){
                        System.out.println(c);
                    }
                }
            }else if(opcion == 3){
                System.out.println("Creacion de cuenta Ahorro...");
                sc.nextLine();
                System.out.print("Ingrese el numero de cuenta: ");
                String nuc = sc.nextLine();

                System.out.print("Ingrese el dni: ");
                long dni = sc.nextLong();

                System.out.print("Ingrese el saldo actual: ");
                double saldo = sc.nextDouble();

                sc.nextLine();

                System.out.print("Ingrese la fecha de (YYYY-MD-DD): ");
                String fecha = sc.nextLine();

                serviceCuenta.crearCuenta(new Ahorro(nuc, dni, saldo, fecha));
                System.out.println("Cuenta creada");


            }else if(opcion == 4){
                System.out.println("Crear cuenta corriente...");
                sc.nextLine();

                System.out.print("Ingrese el numero de cuenta: ");
                String numero = sc.nextLine();

                System.out.print("Ingrese el dni: ");
                long dni = sc.nextLong();

                System.out.print("Ingrese el saldo actual: ");
                double saldo = sc.nextDouble();

                System.out.print("Ingrese el impuesto: ");
                double impuesto = sc.nextDouble();

                serviceCuenta.crearCuenta(new Corriente(numero, dni, saldo, impuesto));
                System.out.println("Cuenta creada correctamente");
            }else if(opcion == 5){

                System.out.print("Ingrese el numero de la cuenta:");
                sc.nextLine();
                String numero = sc.nextLine();

                for(Cuenta c: cuentas){
                    if(c.getNumeroCuenta().equals(numero)){
                        System.out.println(c);
                    }
                }
            }else if(opcion == 6){
                System.out.println("Saliendooo........");
                break;
            }

        }
    }
}
