package repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Balance;

public class BalanceRepository {

    private final List<Balance> storage = new ArrayList<>();

    public BalanceRepository(){
        initData();
    }

    public void initData(){
        storage.add(new Balance(LocalDate.of(2025,11,1)," Deposito inicial ",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(100000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,2)," Deposito inicial ",new BigDecimal(200000.0),BigDecimal.ZERO,new BigDecimal(200000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,3)," Deposito inicial ",new BigDecimal(300000.0),BigDecimal.ZERO,new BigDecimal(300000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,4)," Deposito inicial ",new BigDecimal(400000.0),BigDecimal.ZERO,new BigDecimal(400000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,5)," Deposito inicial ",new BigDecimal(500000.0),BigDecimal.ZERO,new BigDecimal(500000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,6)," Deposito inicial ",new BigDecimal(600000.0),BigDecimal.ZERO,new BigDecimal(600000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,7)," Deposito inicial ",new BigDecimal(700000.0),BigDecimal.ZERO,new BigDecimal(700000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,8)," Deposito inicial ",new BigDecimal(800000.0),BigDecimal.ZERO,new BigDecimal(800000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,9)," Deposito inicial ",new BigDecimal(900000.0),BigDecimal.ZERO,new BigDecimal(900000.0)));
        storage.add(new Balance(LocalDate.of(2025,11,10)," Deposito inicial ",new BigDecimal(1000000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
    }


    public Balance save(Balance balance){
        if(balance == null || balance.getDate() == null ){
            throw new IllegalArgumentException("Lo sentimos la fecha no puede estar vacia ");
        }

        storage.removeIf(a -> a.getDate().equals(balance.getDate()));
        storage.add(balance);
        return balance;
    }

    public Optional<Balance> findById(LocalDate date){
        if(date == null ) return Optional.empty();
        return storage.stream().filter(a -> date.equals(a.getDate())).findFirst();
    }

    public List<Balance> findAll(){
        return new ArrayList<>(storage);
    }

    public boolean deleteById(LocalDate date){
        return findById(date).map(storage::remove).orElse(false);
    }

    public boolean existsById(LocalDate date){
        return storage.stream().anyMatch(a -> date != null && date.equals(a.getDate()));
    }


    
}
