package services;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

import model.Loans;
import repositories.LoansRepository;

public class LoansService implements ILoansService {

    private final LoansRepository repository;

    public LoansService(){
        this(new LoansRepository());
    }

    public LoansService(LoansRepository repository){
        this.repository = repository;
        
    }

    @Override
    public Loans save(Loans loan) {
        return repository.save(loan);
    }

    @Override
    public Optional<Loans> findById(String id) {
        try {
            LocalDate date = LocalDate.parse(id);
            return repository.findById(date);
        } catch (DateTimeParseException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Loans> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean deleteById(String id) {
        try {
            LocalDate date = LocalDate.parse(id);
            return repository.deleteById(date);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

}
