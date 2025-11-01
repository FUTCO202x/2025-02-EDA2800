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

    public void initData(){
        storage.add(new Loans(LocalDate.of(2025, 11, 1),"Home",new BigDecimal("1000000.0"),BigDecimal.ZERO,new BigDecimal("10000.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 2),"Vehicle",new BigDecimal("2000000.0"),BigDecimal.ZERO,new BigDecimal("40000.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 3),"Home",new BigDecimal("3500000.0"),BigDecimal.ZERO,new BigDecimal("121212.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 4),"Personal",new BigDecimal("500000.0"),BigDecimal.ZERO,new BigDecimal("12345678.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 5),"Vehicle",new BigDecimal("112000000.0"),BigDecimal.ZERO,new BigDecimal("12098.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 6),"Personal",new BigDecimal("1000000.0"),BigDecimal.ZERO,new BigDecimal("20300.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 7),"Vehicle",new BigDecimal("8000000.0"),BigDecimal.ZERO,new BigDecimal("234567.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 8),"Personal",new BigDecimal("9000000.0"),BigDecimal.ZERO,new BigDecimal("3136441642.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 9),"Personal",new BigDecimal("10000000.0"),BigDecimal.ZERO,new BigDecimal("3108035688.0")));
        storage.add(new Loans(LocalDate.of(2025, 11, 10),"Home",new BigDecimal("11000000.0"),BigDecimal.ZERO,new BigDecimal("20.0")));
    }

    public Loans save(Loans loans){
        if(loans == null || loans.getDate() == null){
            throw new IllegalArgumentException("La fecha no puede estar vacia");
        }

        storage.removeIf(a -> a.getDate().equals(loans.getDate()));
        storage.add(loans);
        return loans;
    }

    public Optional<Loans> findById(LocalDate date){
        if(date == null ) return Optional.empty();
        return storage.stream().filter(a ->date.equals(a.getDate())).findFirst();
    }

    public List<Loans> findAll(){
        return new ArrayList<>(storage);
    }

    public boolean deleteById(LocalDate date){
        return findById(date).map(storage::remove).orElse(false);
    }

    public boolean existsById(LocalDate date){
        return storage.stream().anyMatch(a -> date != null && date.equals(a.getDate()));
    }
}
