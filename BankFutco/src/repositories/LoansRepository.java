package repositories;

import java.util.*;
import model.Loans;

public class LoansRepository {
    private final List<Loans> storage = new ArrayList<>();

    public LoansRepository() {
        initData();
    }

    private void initData() {
        // 10 registros iniciales
        storage.add(new Loans(java.time.LocalDate.of(2023, 1, 10), "Home", new java.math.BigDecimal("150000.00"), new java.math.BigDecimal("30000.00"), new java.math.BigDecimal("120000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 2, 15), "Vehicle", new java.math.BigDecimal("25000.00"), new java.math.BigDecimal("5000.00"), new java.math.BigDecimal("20000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 3, 20), "Personal", new java.math.BigDecimal("10000.00"), new java.math.BigDecimal("2000.00"), new java.math.BigDecimal("8000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 4, 5), "Home", new java.math.BigDecimal("200000.00"), new java.math.BigDecimal("40000.00"), new java.math.BigDecimal("160000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 5, 12), "Vehicle", new java.math.BigDecimal("18000.00"), new java.math.BigDecimal("3000.00"), new java.math.BigDecimal("15000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 6, 18), "Personal", new java.math.BigDecimal("8000.00"), new java.math.BigDecimal("1500.00"), new java.math.BigDecimal("6500.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 7, 22), "Home", new java.math.BigDecimal("175000.00"), new java.math.BigDecimal("25000.00"), new java.math.BigDecimal("150000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 8, 30), "Vehicle", new java.math.BigDecimal("22000.00"), new java.math.BigDecimal("6000.00"), new java.math.BigDecimal("16000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 9, 8), "Personal", new java.math.BigDecimal("12000.00"), new java.math.BigDecimal("4000.00"), new java.math.BigDecimal("8000.00")));
        storage.add(new Loans(java.time.LocalDate.of(2023, 10, 15), "Home", new java.math.BigDecimal("300000.00"), new java.math.BigDecimal("75000.00"), new java.math.BigDecimal("225000.00")));
    }

    public Loans save(Loans loan) {
        if (loan == null || loan.getDate() == null) {
            throw new IllegalArgumentException("Loan o date no puede ser null");
        }
        storage.removeIf(l -> l.getDate().equals(loan.getDate()) && l.getType().equals(loan.getType()));
        storage.add(loan);
        return loan;
    }

    public Optional<Loans> findByDate(java.time.LocalDate date) {
        if (date == null) return Optional.empty();
        return storage.stream().filter(l -> date.equals(l.getDate())).findFirst();
    }

    public List<Loans> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteByDate(java.time.LocalDate date) {
        return findByDate(date).map(storage::remove).orElse(false);
    }

    public boolean existsByDate(java.time.LocalDate date) {
        return storage.stream().anyMatch(l -> date != null && date.equals(l.getDate()));
    }
}