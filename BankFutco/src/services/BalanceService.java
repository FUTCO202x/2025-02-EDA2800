package services;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

import model.Balance;
import repositories.BalanceRepository;

public class BalanceService implements IBalanceService {

    private final BalanceRepository repository;

    public BalanceService(){
        this(new BalanceRepository());
    }

    public BalanceService(BalanceRepository repository) {
        this.repository = repository;
    }



    @Override
    public Balance save(Balance balance) {
        return repository.save(balance);
    }

    @Override
    public Optional<Balance> findById(String id) {
        try {
            LocalDate date = LocalDate.parse(id);
            return repository.findById(date);
        } catch (DateTimeParseException e) {
            return Optional.empty();
        }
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

    @Override
    public List<Balance> findAll() {
        return repository.findAll();
    }

    

    

}
