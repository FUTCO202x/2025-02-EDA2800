package repositories;

import java.util.*;
import model.Balance;

public class BalanceRepository {
    private final List<Balance> storage = new ArrayList<>();

    public BalanceRepository() {
        initData();
    }

    private void initData() {
        // 10 registros iniciales
        storage.add(
                new Balance(java.time.LocalDate.of(2024, 1, 15), "Initial deposit", new java.math.BigDecimal("1000.00"),
                        new java.math.BigDecimal("0.00"), new java.math.BigDecimal("1000.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 1, 20), "Salary", new java.math.BigDecimal("2000.00"),
                new java.math.BigDecimal("0.00"), new java.math.BigDecimal("3000.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 1, 25), "Rent payment", new java.math.BigDecimal("0.00"),
                new java.math.BigDecimal("800.00"), new java.math.BigDecimal("2200.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 1), "Transfer", new java.math.BigDecimal("500.00"),
                new java.math.BigDecimal("0.00"), new java.math.BigDecimal("2700.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 5), "Shopping", new java.math.BigDecimal("0.00"),
                new java.math.BigDecimal("150.00"), new java.math.BigDecimal("2550.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 10), "Bonus", new java.math.BigDecimal("300.00"),
                new java.math.BigDecimal("0.00"), new java.math.BigDecimal("2850.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 15), "Utilities", new java.math.BigDecimal("0.00"),
                new java.math.BigDecimal("120.00"), new java.math.BigDecimal("2730.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 20), "Freelance", new java.math.BigDecimal("700.00"),
                new java.math.BigDecimal("0.00"), new java.math.BigDecimal("3430.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 2, 25), "Dining", new java.math.BigDecimal("0.00"),
                new java.math.BigDecimal("75.00"), new java.math.BigDecimal("3355.00")));
        storage.add(new Balance(java.time.LocalDate.of(2024, 3, 1), "Investment", new java.math.BigDecimal("200.00"),
                new java.math.BigDecimal("0.00"), new java.math.BigDecimal("3555.00")));
    }

    public Balance save(Balance balance) {
        if (balance == null || balance.getDate() == null) {
            throw new IllegalArgumentException("Balance o date no puede ser null");
        }
        storage.removeIf(
                b -> b.getDate().equals(balance.getDate()) && b.getDescription().equals(balance.getDescription()));
        storage.add(balance);
        return balance;
    }

    public Optional<Balance> findByDate(java.time.LocalDate date) {
        if (date == null)
            return Optional.empty();
        return storage.stream().filter(b -> date.equals(b.getDate())).findFirst();
    }

    public List<Balance> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteByDate(java.time.LocalDate date) {
        return findByDate(date).map(storage::remove).orElse(false);
    }

    public boolean existsByDate(java.time.LocalDate date) {
        return storage.stream().anyMatch(b -> date != null && date.equals(b.getDate()));
    }
}