import java.util.List;
import java.util.Scanner;

import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;

public class App {
    /**
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        ServiceCuenta serviceCuenta=new ServiceCuenta();
        //solamente debe usar este vector no se puede crear otros
        List<Cuenta> cuentas=serviceCuenta.obtenerCuentas();
        
        Scanner sc = new Scanner(System.in);
        
        int opciones;
       
    
        
        System.out.println("menu principal");
        System.out.println("1. listar todas las cuentas ahorro");
        System.out.println("2. listar todas las cuentas corrientes ");
        System.out.println("3. crear cuentas de ahorro");
        System.out.println("4. crear cuenta corriente ");
        System.out.println("5. obtener informacion por el numero de cuenta");
        opciones = sc.nextInt();
           
        
      
        switch (opciones){
            case 1:
            System.out.println("cuentas de ahorro");

            for(Cuenta c:serviceCuenta.obtenerCuentas()){
                if (c instanceof Ahorro) {
                    System.out.println("c");

                    
                break;
                }
               }
               
                  case 2:
            System.out.println("cuentas de ahorro");

            for(Cuenta c:serviceCuenta.obtenerCuentas()){
                if (c instanceof Corriente) {
                    System.out.println("c");

                    
                break;
                }
        }  

                   case 3:
            System.out.println("numero de cuenta:.....");

            String numAhorro =
            sc.nextLine();
            System.out.println("CC DEL CLIENTE...");

            Long CCAhorro = 
            sc.nextLong();
            System.out.println("SALDO INICIAL...");
            double saldoAhorro =
            sc.nextDouble();
            sc.nextLine();
            System.out.println("FECHA DE CREACION DE LA CUENTA......");


            
            serviceCuenta.crearCuenta(new Ahorro(numAhorro, opciones, saldoAhorro, numAhorro));
            System.out.println("CUENTA CREADA.......");

            break;

         
            
    }


        

}
}




