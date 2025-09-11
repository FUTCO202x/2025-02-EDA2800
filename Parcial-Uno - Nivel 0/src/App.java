
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import domain.Ahorro;
import domain.Corriente;
import domain.Cuenta;
import service.ServiceCuenta;
// NOMBRES:
// JHONATTAN SAEZ AGAMEZ
//JUAN CORREA RAMOS
public class App {
    public static void main(String[] args) {
        ServiceCuenta serviceCuenta = new ServiceCuenta();
        List<Cuenta> cuentas = serviceCuenta.obtenerCuentas();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n|--- Menú de Cuentas Bancarias ---|\n");
            System.out.println("1. Listar todas las cuentas Ahorro");
            System.out.println("2. Listar todas las cuentas Corriente");
            System.out.println("3. Crear cuenta de Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener información de la cuenta por número");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
    
                case 1:
                System.out.println("\n|--- Cuentas de Ahorro ---|\n");
                        try {
                            for (Cuenta c : cuentas) {
                                
                                if (c instanceof Ahorro) {
                                   
                                    System.out.println(c);
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Error al listar cuentas de Ahorro: " + e.getMessage());
                        }
                        esperar(4000);
                        limpia();
                        break;
                case 2:
                 System.out.println("\n|--- Cuentas Corriente ---|\n");
                   try {
                            for (Cuenta c : cuentas) {
                                if (c instanceof Corriente) {
                                    System.out.println(c);
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Error al listar cuentas Corriente: " + e.getMessage());
                        }
                        esperar(4000);
                        limpia();
                        break;
                case 3:
                   try {
                            System.out.print("Número de cuenta: ");
                            String numA = sc.nextLine();
                            System.out.print("DNI cliente: ");
                            long dniA = sc.nextLong();
                            System.out.print("Saldo actual: ");
                            double saldoA = sc.nextDouble();
                            sc.nextLine();
                            System.out.print("Fecha creación: ");
                            String fecha = sc.nextLine();
                            serviceCuenta.agregarCuenta(new Ahorro(numA, dniA, saldoA, fecha));
                            System.out.println("Cuenta de Ahorro creada correctamente.");
                        } catch (InputMismatchException e) {
                            System.out.println(" Entrada inválida. Verifique el formato de los datos.");
                            sc.nextLine(); 
                        } catch (Exception e) {
                            System.out.println("Error al crear la cuenta de Ahorro: " + e.getMessage());
                        }
                        esperar(2000);
                        limpia();
                        break;
                    
                case 4:
                  try {
                            System.out.print("Número de cuenta: ");
                            String numC = sc.nextLine();
                            System.out.print("DNI cliente: ");
                            long dniC = sc.nextLong();
                            System.out.print("Saldo actual: ");
                            double saldoC = sc.nextDouble();
                            System.out.print("Impuesto: ");
                            double imp = sc.nextDouble();
                            sc.nextLine();
                            serviceCuenta.agregarCuenta(new Corriente(numC, dniC, saldoC, imp));
                            System.out.println("Cuenta Corriente creada correctamente.");
                        } catch (InputMismatchException e) {
                            System.out.println("Entrada inválida. Verifique el formato de los datos.");
                            sc.nextLine();
                        } catch (Exception e) {
                            System.out.println("Error al crear la cuenta Corriente: " + e.getMessage());
                        }
                        esperar(2000);
                        limpia();
                        break;
                case 5:
                    try {
                            System.out.print("Ingrese número de cuenta: ");
                            String buscar = sc.nextLine();
                            Cuenta cuenta = serviceCuenta.buscarPorNumeroCuenta(buscar);
                            if (cuenta != null) {
                                System.out.println(cuenta);
                            } else {
                                System.out.println("Cuenta no encontrada.");
                            }
                        } catch (Exception e) {
                            System.out.println(" Error al buscar la cuenta: " + e.getMessage());
                        }
                        esperar(2000);
                        limpia();
                        break;

                case 0:
    try {
        System.out.print("Seleccione una opción: ");
        String entrada = sc.nextLine();
        int opcionSalida = Integer.parseInt(entrada); 

        if (opcionSalida == 0) {
            System.out.println("Saliendo...");
            esperar(2000);
            limpia();
        }
    } catch (NumberFormatException e) {
        System.out.println("Entrada inválida en la opción de salida. Debe ser un numero.");
    } catch (Exception e) {
        System.out.println("Error al salir: " + e.getMessage());
    }
    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    esperar(2000);
                    limpia();
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
    // Metodo para pausar
      static void esperar(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            System.out.println("La espera fue interrumpida.");
        }
    }
      // Metodo para limpiar la pantalla
    static void limpia() {
        String sistemaOperativo = System.getProperty("os.name").toLowerCase();

        try {
             
            if (sistemaOperativo.contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else if (sistemaOperativo.contains("nix") || sistemaOperativo.contains("nux") || sistemaOperativo.contains("mac")) {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            } else {
                System.out.println("La pantalla no se puede limpiar.");
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Error al intentar limpiar la pantalla: " + e.getMessage());
        }
    }
   
}
