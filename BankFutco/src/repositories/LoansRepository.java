package repositories;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Loans;

public class LoansRepository {
    private final List<Loans> storage = new ArrayList<>();

    public LoansRepository(){
        initData();
    
    }
    
    private void initData(){
        storage.add(new Loans(LocalDate.of(2025, 11, 3), "home", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 10, 2), "personal", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 8, 8), "vehicle", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 4, 7), "home", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 12,23), "personal", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 7, 9), "home", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 9, 5), "vehicle", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 2, 8), "personal", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 1, 1), "home", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));
        storage.add(new Loans(LocalDate.of(2025, 4, 5), "personal", new BigDecimal(100.0),BigDecimal.ZERO,new BigDecimal(2000.0)));

        
    }

    public Loans save(Loans loans){
        if (loans == null || loans.getDate() == null) {
            throw new IllegalArgumentException("Los campos no pueden ser nulos");
            
        }

        storage.removeIf(a -> a.getDate().equals(loans.getDate()));
        storage.add(loans);
        return loans;
    }

    public Optional<Loans> findById(LocalDate date){
        if (date == null ) return Optional.empty();
         return storage.stream().filter(a -> date.equals(a.getDate())).findFirst();
         
    }

    public List<Loans> findAll(){
        return new ArrayList<>(storage);
    }

    public boolean deleteById(LocalDate date){
        return findById(date).map(storage::remove ).orElse(false);        
    }

    public boolean existsById(LocalDate date){
        return storage.stream().anyMatch(a -> date != null && date.equals(a.getDate()));
        
    } 
}
