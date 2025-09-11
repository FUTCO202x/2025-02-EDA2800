import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();

        System.out.println("Presione 1 para listar todas las cuentas de ahorro ");
        System.out.println("Presione 2 para listar todas las cuentas de corriente ");
        System.out.println("Presione 3 para crear cuenta de ahorro ");
        System.out.println("Presione 4 para crear cuenta de corriente");
        System.out.println("Presione 5 para obtener la información de la cuenta por el numero de la cuenta ");
        
        int opc = sc.nextInt();
        sc.nextLine();


        switch (opc) {
            case 1: 
            System.out.println("Lista de todas las cuentas de ahorro: " + serviceCuenta.obtenerCuentas());
            break; 

        default:
    }
    }

   
}
