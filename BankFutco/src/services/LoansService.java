package services;

import java.util.List;
import java.util.Optional;
import model.Loans;
import repositories.LoansRepository;

public class LoansService {
    private final LoansRepository repository;

    public LoansService() {
        this(new LoansRepository());
    }

    public LoansService(LoansRepository repository) {
        this.repository = repository;
    }

    public Loans save(Loans loan) {
        return repository.save(loan);
    }

    public Optional<Loans> findByDate(java.time.LocalDate date) {
        return repository.findByDate(date);
    }

    public List<Loans> findAll() {
        return repository.findAll();
    }

    public boolean deleteByDate(java.time.LocalDate date) {
        return repository.deleteByDate(date);
    }
}