package services;

import java.sql.Date;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import model.Balance;
import repositories.BalanceRepository;


public class BalanceService implements IBalanceService {
    private final BalanceRepository repo;

    public BalanceService(){
        this(new BalanceRepository());
    }

    public BalanceService(BalanceRepository repo){
        this.repo=repo;
    }

    @Override
    public Balance save(Balance balance) {
      return repo.save(balance);  
    }

    @Override
    public Optional<Balance> findById(String id) {
      try {
        LocalDate date = LocalDate.parse(id);
        return repo.findById(date);
      } catch (DateTimeException e) {
        return Optional.empty();
      }
    }

    @Override
    public List<Balance> findAll() {
        return repo.findAll();
    }

    @Override
    public boolean deleteById(String id) {
        try {
            LocalDate date = LocalDate.parse(id); 
            return repo.deleteById(date);
        } catch (DateTimeException e) {
            return false;
        }
    }

}

