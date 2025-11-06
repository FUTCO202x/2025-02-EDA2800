package services;

import java.util.List;
import java.util.Optional;
import model.Balance;
import repositories.BalanceRepository;

public class BalanceService {
    private final BalanceRepository repository;

    public BalanceService() {
        this(new BalanceRepository());
    }

    public BalanceService(BalanceRepository repository) {
        this.repository = repository;
    }

    public Balance save(Balance balance) {
        return repository.save(balance);
    }

    public Optional<Balance> findByDate(java.time.LocalDate date) {
        return repository.findByDate(date);
    }

    public List<Balance> findAll() {
        return repository.findAll();
    }

    public boolean deleteByDate(java.time.LocalDate date) {
        return repository.deleteByDate(date);
    }
}