import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;
import model.Account;
import model.Balance;
import model.Cards;
import model.Loans;
import services.AccountService;
import services.BalanceService;
import services.CardsService;
import services.LoansService;

public class App {
    private static AccountService accountService = new AccountService();
    private static BalanceService balanceService = new BalanceService();
    private static CardsService cardsService = new CardsService();
    private static LoansService loansService = new LoansService();

    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            boolean ejecutando = true;
            while (ejecutando) {
                imprimirMenuPrincipal();
                String opcion = sc.nextLine().trim();
                switch (opcion) {
                    case "1":
                        ejecutarMenuCuentas(sc);
                        break;
                    case "2":
                        ejecutarMenuBalances(sc);
                        break;
                    case "3":
                        ejecutarMenuPrestamos(sc);
                        break;
                    case "4":
                        ejecutarMenuTarjetas(sc);
                        break;
                    case "0":
                        ejecutando = false;
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
        }
    }

    private static void imprimirMenuPrincipal() {
        System.out.println("\n=== SISTEMA BANCARIO ===");
        System.out.println("1. Gestión de Cuentas");
        System.out.println("2. Gestión de Balances");
        System.out.println("3. Gestión de Préstamos");
        System.out.println("4. Gestión de Tarjetas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void ejecutarMenuCuentas(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            imprimirMenuCRUD("CUENTAS");
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1":
                    System.out.println("\n--- CREAR NUEVA CUENTA ---");
                    System.out.print("Número de cuenta: ");
                    String numCuenta = sc.nextLine().trim();
                    System.out.print("Nombre del titular: ");
                    String titular = sc.nextLine().trim();
                    System.out.print("Email: ");
                    String email = sc.nextLine().trim();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine().trim();
                    System.out.print("Tipo de cuenta (Ahorros/Corriente): ");
                    String tipo = sc.nextLine().trim();
                    System.out.print("Dirección: ");
                    String direccion = sc.nextLine().trim();
                    
                    Account nuevaCuenta = new Account(numCuenta, titular, email, telefono, tipo, direccion);
                    accountService.save(nuevaCuenta);
                    System.out.println("✅ Cuenta creada exitosamente: " + numCuenta);
                    break;
                    
                case "2":
                    System.out.println("\n--- BUSCAR CUENTA POR ID ---");
                    System.out.print("Ingrese el número de cuenta: ");
                    String idBuscar = sc.nextLine().trim();
                    accountService.findById(idBuscar).ifPresentOrElse(
                        cuenta -> {
                            System.out.println("✅ Cuenta encontrada:");
                            System.out.println(cuenta);
                        },
                        () -> System.out.println("❌ Cuenta con número " + idBuscar + " no encontrada.")
                    );
                    break;
                    
                case "3":
                    System.out.println("\n--- LISTA DE TODAS LAS CUENTAS ---");
                    var cuentas = accountService.findAll();
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas registradas.");
                    } else {
                        cuentas.forEach(System.out::println);
                        System.out.println("Total: " + cuentas.size() + " cuentas");
                    }
                    break;
                    
                case "4":
                    System.out.println("\n--- ACTUALIZAR CUENTA ---");
                    System.out.print("Ingrese el número de cuenta a actualizar: ");
                    String idActualizar = sc.nextLine().trim();
                    if (accountService.findById(idActualizar).isPresent()) {
                        System.out.print("Nuevo nombre del titular: ");
                        String nuevoTitular = sc.nextLine().trim();
                        System.out.print("Nuevo email: ");
                        String nuevoEmail = sc.nextLine().trim();
                        System.out.print("Nuevo teléfono: ");
                        String nuevoTelefono = sc.nextLine().trim();
                        System.out.print("Nuevo tipo de cuenta: ");
                        String nuevoTipo = sc.nextLine().trim();
                        System.out.print("Nueva dirección: ");
                        String nuevaDireccion = sc.nextLine().trim();
                        
                        Account cuentaActualizada = new Account(idActualizar, nuevoTitular, nuevoEmail, nuevoTelefono, nuevoTipo, nuevaDireccion);
                        accountService.save(cuentaActualizada);
                        System.out.println("✅ Cuenta actualizada exitosamente: " + idActualizar);
                    } else {
                        System.out.println("❌ Cuenta no encontrada.");
                    }
                    break;
                    
                case "5":
                    System.out.println("\n--- ELIMINAR CUENTA ---");
                    System.out.print("Ingrese el número de cuenta a eliminar: ");
                    String idEliminar = sc.nextLine().trim();
                    boolean eliminado = accountService.deleteById(idEliminar);
                    System.out.println(eliminado ? "✅ Cuenta eliminada exitosamente." : "❌ Cuenta no encontrada.");
                    break;
                    
                case "0":
                    volver = true;
                    break;
                    
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void ejecutarMenuBalances(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            imprimirMenuCRUD("BALANCES");
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1":
                    System.out.println("\n--- CREAR NUEVO BALANCE ---");
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine().trim());
                    System.out.print("Descripción: ");
                    String descripcion = sc.nextLine().trim();
                    System.out.print("Entrada de efectivo: ");
                    BigDecimal entrada = new BigDecimal(sc.nextLine().trim());
                    System.out.print("Salida de efectivo: ");
                    BigDecimal salida = new BigDecimal(sc.nextLine().trim());
                    System.out.print("Balance de cierre: ");
                    BigDecimal cierre = new BigDecimal(sc.nextLine().trim());
                    
                    Balance nuevoBalance = new Balance(fecha, descripcion, entrada, salida, cierre);
                    balanceService.save(nuevoBalance);
                    System.out.println("✅ Balance creado exitosamente para fecha: " + fecha);
                    break;
                    
                case "2":
                    System.out.println("\n--- BUSCAR BALANCE POR FECHA ---");
                    System.out.print("Ingrese la fecha (YYYY-MM-DD): ");
                    LocalDate fechaBuscar = LocalDate.parse(sc.nextLine().trim());
                    balanceService.findByDate(fechaBuscar).ifPresentOrElse(
                        balance -> {
                            System.out.println("✅ Balance encontrado:");
                            System.out.println(balance);
                        },
                        () -> System.out.println("❌ Balance con fecha " + fechaBuscar + " no encontrado.")
                    );
                    break;
                    
                case "3":
                    System.out.println("\n--- LISTA DE TODOS LOS BALANCES ---");
                    var balances = balanceService.findAll();
                    if (balances.isEmpty()) {
                        System.out.println("No hay balances registrados.");
                    } else {
                        balances.forEach(System.out::println);
                        System.out.println("Total: " + balances.size() + " balances");
                    }
                    break;
                    
                case "4":
                    System.out.println("\n--- ACTUALIZAR BALANCE ---");
                    System.out.print("Ingrese la fecha del balance a actualizar (YYYY-MM-DD): ");
                    LocalDate fechaActualizar = LocalDate.parse(sc.nextLine().trim());
                    if (balanceService.findByDate(fechaActualizar).isPresent()) {
                        System.out.print("Nueva descripción: ");
                        String nuevaDescripcion = sc.nextLine().trim();
                        System.out.print("Nueva entrada de efectivo: ");
                        BigDecimal nuevaEntrada = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Nueva salida de efectivo: ");
                        BigDecimal nuevaSalida = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Nuevo balance de cierre: ");
                        BigDecimal nuevoCierre = new BigDecimal(sc.nextLine().trim());
                        
                        Balance balanceActualizado = new Balance(fechaActualizar, nuevaDescripcion, nuevaEntrada, nuevaSalida, nuevoCierre);
                        balanceService.save(balanceActualizado);
                        System.out.println("✅ Balance actualizado exitosamente para fecha: " + fechaActualizar);
                    } else {
                        System.out.println("❌ Balance no encontrado.");
                    }
                    break;
                    
                case "5":
                    System.out.println("\n--- ELIMINAR BALANCE ---");
                    System.out.print("Ingrese la fecha del balance a eliminar (YYYY-MM-DD): ");
                    LocalDate fechaEliminar = LocalDate.parse(sc.nextLine().trim());
                    boolean eliminado = balanceService.deleteByDate(fechaEliminar);
                    System.out.println(eliminado ? "✅ Balance eliminado exitosamente." : "❌ Balance no encontrado.");
                    break;
                    
                case "0":
                    volver = true;
                    break;
                    
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void ejecutarMenuPrestamos(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            imprimirMenuCRUD("PRÉSTAMOS");
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1":
                    System.out.println("\n--- CREAR NUEVO PRÉSTAMO ---");
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine().trim());
                    System.out.print("Tipo (Hipotecario/Vehículo/Personal): ");
                    String tipo = sc.nextLine().trim();
                    System.out.print("Total del préstamo: ");
                    BigDecimal total = new BigDecimal(sc.nextLine().trim());
                    System.out.print("Monto pagado: ");
                    BigDecimal pagado = new BigDecimal(sc.nextLine().trim());
                    System.out.print("Monto pendiente: ");
                    BigDecimal pendiente = new BigDecimal(sc.nextLine().trim());
                    
                    Loans nuevoPrestamo = new Loans(fecha, tipo, total, pagado, pendiente);
                    loansService.save(nuevoPrestamo);
                    System.out.println("✅ Préstamo creado exitosamente para fecha: " + fecha);
                    break;
                    
                case "2":
                    System.out.println("\n--- BUSCAR PRÉSTAMO POR FECHA ---");
                    System.out.print("Ingrese la fecha (YYYY-MM-DD): ");
                    LocalDate fechaBuscar = LocalDate.parse(sc.nextLine().trim());
                    loansService.findByDate(fechaBuscar).ifPresentOrElse(
                        prestamo -> {
                            System.out.println("✅ Préstamo encontrado:");
                            System.out.println(prestamo);
                        },
                        () -> System.out.println("❌ Préstamo con fecha " + fechaBuscar + " no encontrado.")
                    );
                    break;
                    
                case "3":
                    System.out.println("\n--- LISTA DE TODOS LOS PRÉSTAMOS ---");
                    var prestamos = loansService.findAll();
                    if (prestamos.isEmpty()) {
                        System.out.println("No hay préstamos registrados.");
                    } else {
                        prestamos.forEach(System.out::println);
                        System.out.println("Total: " + prestamos.size() + " préstamos");
                    }
                    break;
                    
                case "4":
                    System.out.println("\n--- ACTUALIZAR PRÉSTAMO ---");
                    System.out.print("Ingrese la fecha del préstamo a actualizar (YYYY-MM-DD): ");
                    LocalDate fechaActualizar = LocalDate.parse(sc.nextLine().trim());
                    if (loansService.findByDate(fechaActualizar).isPresent()) {
                        System.out.print("Nuevo tipo: ");
                        String nuevoTipo = sc.nextLine().trim();
                        System.out.print("Nuevo total del préstamo: ");
                        BigDecimal nuevoTotal = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Nuevo monto pagado: ");
                        BigDecimal nuevoPagado = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Nuevo monto pendiente: ");
                        BigDecimal nuevoPendiente = new BigDecimal(sc.nextLine().trim());
                        
                        Loans prestamoActualizado = new Loans(fechaActualizar, nuevoTipo, nuevoTotal, nuevoPagado, nuevoPendiente);
                        loansService.save(prestamoActualizado);
                        System.out.println("✅ Préstamo actualizado exitosamente para fecha: " + fechaActualizar);
                    } else {
                        System.out.println("❌ Préstamo no encontrado.");
                    }
                    break;
                    
                case "5":
                    System.out.println("\n--- ELIMINAR PRÉSTAMO ---");
                    System.out.print("Ingrese la fecha del préstamo a eliminar (YYYY-MM-DD): ");
                    LocalDate fechaEliminar = LocalDate.parse(sc.nextLine().trim());
                    boolean eliminado = loansService.deleteByDate(fechaEliminar);
                    System.out.println(eliminado ? "✅ Préstamo eliminado exitosamente." : "❌ Préstamo no encontrado.");
                    break;
                    
                case "0":
                    volver = true;
                    break;
                    
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void ejecutarMenuTarjetas(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            imprimirMenuCRUD("TARJETAS");
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1":
                    System.out.println("\n--- CREAR NUEVA TARJETA ---");
                    System.out.print("Número de tarjeta: ");
                    String numero = sc.nextLine().trim();
                    System.out.print("Tipo (Crédito/Débito): ");
                    String tipo = sc.nextLine().trim();
                    System.out.print("Límite total: ");
                    BigDecimal limite = new BigDecimal(sc.nextLine().trim());
                    System.out.print("Monto utilizado: ");
                    BigDecimal utilizado = new BigDecimal(sc.nextLine().trim());
                    
                    // CALCULAR DISPONIBLE AUTOMÁTICAMENTE
                    BigDecimal disponible = limite.subtract(utilizado);
                    System.out.println("💡 Disponible calculado automáticamente: " + disponible);
                    
                    Cards nuevaTarjeta = new Cards(numero, tipo, limite, utilizado, disponible);
                    cardsService.save(nuevaTarjeta);
                    System.out.println("✅ Tarjeta creada exitosamente: " + numero);
                    break;
                    
                case "2":
                    System.out.println("\n--- BUSCAR TARJETA POR NÚMERO ---");
                    System.out.print("Ingrese el número de tarjeta: ");
                    String numeroBuscar = sc.nextLine().trim();
                    cardsService.findById(numeroBuscar).ifPresentOrElse(
                        tarjeta -> {
                            System.out.println("✅ Tarjeta encontrada:");
                            System.out.println(tarjeta);
                        },
                        () -> System.out.println("❌ Tarjeta con número " + numeroBuscar + " no encontrada.")
                    );
                    break;
                    
                case "3":
                    System.out.println("\n--- LISTA DE TODAS LAS TARJETAS ---");
                    var tarjetas = cardsService.findAll();
                    if (tarjetas.isEmpty()) {
                        System.out.println("No hay tarjetas registradas.");
                    } else {
                        tarjetas.forEach(System.out::println);
                        System.out.println("Total: " + tarjetas.size() + " tarjetas");
                    }
                    break;
                    
                case "4":
                    System.out.println("\n--- ACTUALIZAR TARJETA ---");
                    System.out.print("Ingrese el número de tarjeta a actualizar: ");
                    String numeroActualizar = sc.nextLine().trim();
                    if (cardsService.findById(numeroActualizar).isPresent()) {
                        System.out.print("Nuevo tipo: ");
                        String nuevoTipo = sc.nextLine().trim();
                        System.out.print("Nuevo límite total: ");
                        BigDecimal nuevoLimite = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Nuevo monto utilizado: ");
                        BigDecimal nuevoUtilizado = new BigDecimal(sc.nextLine().trim());
                        
                        // CALCULAR NUEVO DISPONIBLE AUTOMÁTICAMENTE
                        BigDecimal nuevoDisponible = nuevoLimite.subtract(nuevoUtilizado);
                        System.out.println("💡 Nuevo disponible calculado automáticamente: " + nuevoDisponible);
                        
                        Cards tarjetaActualizada = new Cards(numeroActualizar, nuevoTipo, nuevoLimite, nuevoUtilizado, nuevoDisponible);
                        cardsService.save(tarjetaActualizada);
                        System.out.println("✅ Tarjeta actualizada exitosamente: " + numeroActualizar);
                    } else {
                        System.out.println("❌ Tarjeta no encontrada.");
                    }
                    break;
                    
                case "5":
                    System.out.println("\n--- ELIMINAR TARJETA ---");
                    System.out.print("Ingrese el número de tarjeta a eliminar: ");
                    String numeroEliminar = sc.nextLine().trim();
                    boolean eliminado = cardsService.deleteById(numeroEliminar);
                    System.out.println(eliminado ? "✅ Tarjeta eliminada exitosamente." : "❌ Tarjeta no encontrada.");
                    break;
                    
                case "0":
                    volver = true;
                    break;
                    
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void imprimirMenuCRUD(String entidad) {
        System.out.println("\n=== GESTIÓN DE " + entidad + " ===");
        System.out.println("1. Crear " + entidad);
        System.out.println("2. Buscar " + entidad);
        System.out.println("3. Listar todos los " + entidad);
        System.out.println("4. Actualizar " + entidad);
        System.out.println("5. Eliminar " + entidad);
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
    }
}