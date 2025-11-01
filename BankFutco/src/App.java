import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Scanner;

import model.Account;
import model.Balance;
import model.Cards;
import model.Loans;
import repositories.AccountRepository;
import repositories.BalanceRepository;
import repositories.CardsRepository;
import repositories.LoansRepository;

public class App {
    private static final Scanner sc = new Scanner(System.in);

    // Repositorios
    private static final AccountRepository accrepository = new AccountRepository();
    private static final BalanceRepository balRepository = new BalanceRepository();
    private static final CardsRepository cardRepository = new CardsRepository();
    private static final LoansRepository loRepository = new LoansRepository();

    public static void main(String[] args) {
        boolean salir = false;

        while (!salir) {
            System.out.println("");
            System.out.println("|||--- MENÚ PRINCIPAL ---|||");
            System.out.println("1. Cuentas");
            System.out.println("2. Tarjetas");
            System.out.println("3. Saldos");
            System.out.println("4. Préstamos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> menuAccounts();
                case 2 -> menuCards();
                case 3 -> menuBalances();
                case 4 -> menuLoans();
                case 5 -> salir = true;
                default -> System.out.println("v(-°n°-)v Opción inválida, intente de nuevo.");
            }
        }
    }

    // ---------------- MENÚ CUENTAS ------------------------
    private static void menuAccounts() {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n--- MENÚ CUENTAS ---");
            System.out.println("1. Create");
            System.out.println("2. Read by ID");
            System.out.println("3. List all");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Número de cuenta: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre: ");
                    String name = sc.nextLine();
                    System.out.print("Correo electrónico: ");
                    String email = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String numero = sc.nextLine();
                    System.out.print("Tipo de cuenta (Ahorros, Corriente...): ");
                    String type = sc.nextLine();
                    System.out.print("Dirección: ");
                    String direc = sc.nextLine();

                    Account acc = new Account(id, name, email, numero, type, direc);
                    accrepository.save(acc);
                    System.out.println("O(∩_∩)O Cuenta creada correctamente.");
                }

                case 2 -> {
                    System.out.print("Ingrese el número de cuenta: ");
                    String id = sc.nextLine();
                    Optional<Account> found = accrepository.findById(id);
                    System.out.println(found.map(Object::toString).orElse("(⌐■_■) Cuenta no encontrada."));
                }

                case 3 -> accrepository.findAll().forEach(System.out::println);

                case 4 -> {
                    System.out.print("Número de cuenta a actualizar: ");
                    String id = sc.nextLine();
                    Optional<Account> existing = accrepository.findById(id);

                    if (existing.isPresent()) {
                        Account acc = existing.get();
                        System.out.print("Nuevo nombre (" + acc.getName() + "): ");
                        acc.setName(sc.nextLine());
                        accrepository.save(acc);
                        System.out.println("✪ ω ✪ Cuenta actualizada.");
                    } else {
                        System.out.println("(⌐■_■) Cuenta no encontrada.");
                    }
                }

                case 5 -> {
                    System.out.print("Número de cuenta a eliminar: ");
                    String id = sc.nextLine();
                    if (accrepository.deleteById(id))
                        System.out.println("Cuenta eliminada correctamente.");
                    else
                        System.out.println("(⌐■_■) Cuenta no encontrada.");
                }

                case 0 -> volver = true;
                default -> System.out.println("O(∩_∩)O Opción inválida.");
            }
        }
    }

    // ----------- MENÚ TARJETAS ----------
    public static void menuCards() {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n--- MENÚ TARJETAS ---");
            System.out.println("1. Create");
            System.out.println("2. Read by ID");
            System.out.println("3. List all");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Número de tarjeta: ");
                    String num = sc.nextLine();
                    System.out.print("Tipo de tarjeta (Credito o debito): ");
                    String tipo = sc.nextLine();
                    System.out.print("Límite total: ");
                    BigDecimal limit = new BigDecimal(sc.nextLine());
                    Cards card = new Cards(num, tipo, limit, BigDecimal.ZERO, limit);
                    cardRepository.save(card);
                    System.out.println("O(n_n)O Tarjeta creada correctamente.");
                }

                case 2 -> {
                    System.out.print("Ingrese el número de tarjeta: ");
                    String id = sc.nextLine();
                    System.out.println(cardRepository.findById(id)
                            .map(Object::toString)
                            .orElse("(⌐■_■) Tarjeta no encontrada."));
                }

                case 3 -> cardRepository.findAll().forEach(System.out::println);

                case 4 -> {
                    System.out.print("Número de tarjeta a actualizar: ");
                    String id = sc.nextLine();
                    var card = cardRepository.findById(id);
                    if (card.isPresent()) {
                        Cards c = card.get();
                        System.out.print("Nuevo límite (" + c.getTotalLimit() + "): ");
                        c.setTotalLimit(new BigDecimal(sc.nextLine()));
                        cardRepository.save(c);
                        System.out.println("✪ ω ✪ Tarjeta actualizada.");
                    } else {
                        System.out.println("(⌐■_■) Tarjeta no encontrada.");
                    }
                }

                case 5 -> {
                    System.out.print("Número de tarjeta a eliminar: ");
                    String id = sc.nextLine();
                    if (cardRepository.deleteById(id))
                        System.out.println(" Tarjeta eliminada correctamente.");
                    else
                        System.out.println("(⌐■_■) Tarjeta no encontrada.");
                }

                case 0 -> volver = true;
                default -> System.out.println("O(n_n)O Opción inválida.");
            }
        }
    }

    // ----------- MENÚ SALDOS ----------
    private static void menuBalances() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MENÚ SALDOS ---");
            System.out.println("1. Create");
            System.out.println("2. Read by date");
            System.out.println("3. List all");
            System.out.println("4. Delete");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine());
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();
                    System.out.print("Ingresos: ");
                    BigDecimal in = new BigDecimal(sc.nextLine());
                    System.out.print("Egresos: ");
                    BigDecimal out = new BigDecimal(sc.nextLine());
                    System.out.print("Saldo final: ");
                    BigDecimal close = new BigDecimal(sc.nextLine());
                    balRepository.save(new Balance(fecha, desc, in, out, close));
                    System.out.println("O(n_n)O Balance creado correctamente.");
                }

                case 2 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    System.out.println(balRepository.findById(date)
                            .map(Object::toString)
                            .orElse("(⌐■_■) Balance no encontrado."));
                }

                case 3 -> balRepository.findAll().forEach(System.out::println);

                case 4 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    if (balRepository.deleteById(date))
                        System.out.println("(～￣▽￣)～ Balance eliminado correctamente.");
                    else
                        System.out.println("(⌐■_■) Balance no encontrado.");
                }

                case 0 -> volver = true;
                default -> System.out.println("O(∩_∩)O Opción inválida.");
            }
        }
    }

    // ----------- MENÚ PRÉSTAMOS ----------
    private static void menuLoans() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MENÚ PRÉSTAMOS ---");
            System.out.println("1. Create");
            System.out.println("2. Read by date");
            System.out.println("3. List all");
            System.out.println("4. Delete");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate d = LocalDate.parse(sc.nextLine());
                    System.out.print("Tipo: ");
                    String t = sc.nextLine();
                    System.out.print("Monto total: ");
                    BigDecimal total = new BigDecimal(sc.nextLine());
                    System.out.print("Monto pagado: ");
                    BigDecimal paid = new BigDecimal(sc.nextLine());
                    System.out.print("Monto pendiente: ");
                    BigDecimal out = new BigDecimal(sc.nextLine());
                    loRepository.save(new Loans(d, t, total, paid, out));
                    System.out.println("O(∩_∩)O Préstamo creado correctamente.");
                }

                case 2 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    System.out.println(loRepository.findById(date)
                            .map(Object::toString)
                            .orElse("(⌐■_■) Préstamo no encontrado."));
                }

                case 3 -> loRepository.findAll().forEach(System.out::println);

                case 4 -> {
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    if (loRepository.deleteById(date))
                        System.out.println(" Préstamo eliminado correctamente.");
                    else
                        System.out.println("(⌐■_■) Préstamo no encontrado.");
                }

                case 0 -> volver = true;
                default -> System.out.println("O(∩_∩)O Opción inválida.");
            }
        }
    }
}
