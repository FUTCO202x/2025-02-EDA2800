package repositories;

import java.util.*;
import model.Cards;

public class CardsRepository {
    private final List<Cards> storage = new ArrayList<>();

    public CardsRepository() {
        initData();
    }

    private void initData() {
        // 10 registros iniciales
        storage.add(new Cards("4111111111111111", "Credit", new java.math.BigDecimal("5000.00"), new java.math.BigDecimal("1200.00"), new java.math.BigDecimal("3800.00")));
        storage.add(new Cards("4222222222222222", "Debit", new java.math.BigDecimal("10000.00"), new java.math.BigDecimal("2500.00"), new java.math.BigDecimal("7500.00")));
        storage.add(new Cards("4333333333333333", "Credit", new java.math.BigDecimal("3000.00"), new java.math.BigDecimal("800.00"), new java.math.BigDecimal("2200.00")));
        storage.add(new Cards("4444444444444444", "Debit", new java.math.BigDecimal("8000.00"), new java.math.BigDecimal("1500.00"), new java.math.BigDecimal("6500.00")));
        storage.add(new Cards("4555555555555555", "Credit", new java.math.BigDecimal("7000.00"), new java.math.BigDecimal("3000.00"), new java.math.BigDecimal("4000.00")));
        storage.add(new Cards("4666666666666666", "Debit", new java.math.BigDecimal("12000.00"), new java.math.BigDecimal("4500.00"), new java.math.BigDecimal("7500.00")));
        storage.add(new Cards("4777777777777777", "Credit", new java.math.BigDecimal("4000.00"), new java.math.BigDecimal("1000.00"), new java.math.BigDecimal("3000.00")));
        storage.add(new Cards("4888888888888888", "Debit", new java.math.BigDecimal("9000.00"), new java.math.BigDecimal("2000.00"), new java.math.BigDecimal("7000.00")));
        storage.add(new Cards("4999999999999999", "Credit", new java.math.BigDecimal("6000.00"), new java.math.BigDecimal("2200.00"), new java.math.BigDecimal("3800.00")));
        storage.add(new Cards("4000000000000000", "Debit", new java.math.BigDecimal("15000.00"), new java.math.BigDecimal("6000.00"), new java.math.BigDecimal("9000.00")));
    }

    public Cards save(Cards card) {
        if (card == null || card.getCardNumber() == null) {
            throw new IllegalArgumentException("Card o cardNumber no puede ser null");
        }
        storage.removeIf(c -> c.getCardNumber().equals(card.getCardNumber()));
        storage.add(card);
        return card;
    }

    public Optional<Cards> findById(String cardNumber) {
        if (cardNumber == null) return Optional.empty();
        return storage.stream().filter(c -> cardNumber.equals(c.getCardNumber())).findFirst();
    }

    public List<Cards> findAll() {
        return new ArrayList<>(storage);
    }

    public boolean deleteById(String cardNumber) {
        return findById(cardNumber).map(storage::remove).orElse(false);
    }

    public boolean existsById(String cardNumber) {
        return storage.stream().anyMatch(c -> cardNumber != null && cardNumber.equals(c.getCardNumber()));
    }
}