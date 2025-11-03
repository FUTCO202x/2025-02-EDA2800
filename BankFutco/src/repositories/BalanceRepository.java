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
    storage.add(new Balance(LocalDate.of(2005, 7, 2), "Fecha", new BigDecimal(87.0),BigDecimal.ZERO, new BigDecimal(77.0)));
    storage.add(new Balance(LocalDate.of(2004, 1, 5), "Fecha", new BigDecimal(45.0),BigDecimal.ZERO, new BigDecimal(72.0)));
    storage.add(new Balance(LocalDate.of(2433, 7, 7), "Fecha", new BigDecimal(875.0),BigDecimal.ZERO, new BigDecimal(777.0)));
    storage.add(new Balance(LocalDate.of(1986, 9, 3), "Fecha", new BigDecimal(76.0),BigDecimal.ZERO, new BigDecimal(89.0)));
    storage.add(new Balance(LocalDate.of(2300, 11,3), "Fecha", new BigDecimal(21.0),BigDecimal.ZERO, new BigDecimal(45.0)));
    storage.add(new Balance(LocalDate.of(2225, 8, 5), "Fecha", new BigDecimal(54.0),BigDecimal.ZERO, new BigDecimal(65.0)));
    storage.add(new Balance(LocalDate.of(2089, 4, 7), "Fecha", new BigDecimal(10000.0),BigDecimal.ZERO, new BigDecimal(55.0)));
    storage.add(new Balance(LocalDate.of(7777, 2, 8), "Fecha", new BigDecimal(98.0),BigDecimal.ZERO, new BigDecimal(87.0)));
    storage.add(new Balance(LocalDate.of(6666, 1, 9), "Fecha", new BigDecimal(34.0),BigDecimal.ZERO, new BigDecimal(23.0)));
    storage.add(new Balance(LocalDate.of(2222, 4, 8), "Fecha", new BigDecimal(45.0),BigDecimal.ZERO, new BigDecimal(12.0)));
    storage.add(new Balance(LocalDate.of(2333, 2, 10), "Fecha", new BigDecimal(66.0),BigDecimal.ZERO, new BigDecimal(99.0)));
    
 }

 public Balance save(Balance balance) {
    if (balance == null || balance.getDate()== null){
        throw new IllegalArgumentException("klk");        
    }

    storage.removeIf(a -> a.getDate().equals(balance.getDate()));
    storage.add(balance);
    return balance;

 }

 public Optional<Balance> findById(LocalDate date){
    if (date == null) return Optional.empty();

    return storage.stream().filter( a-> date.equals(a.getDate())).findFirst();

 }

 public List<Balance> findAll(){
    return new ArrayList<>(storage);
 }

 public boolean deleteById(LocalDate date){
    return findById(date).map(storage::remove).orElse(false);

 }

 public boolean existsById(LocalDate date){
    return storage.stream().anyMatch(a-> date!= null && date.equals(a.getDate()));
 }





}

