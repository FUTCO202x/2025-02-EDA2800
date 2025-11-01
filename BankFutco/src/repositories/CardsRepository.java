package repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Cards;

public class CardsRepository {

    private final List<Cards> storage = new ArrayList<>();

    public CardsRepository(){
        initData();
    }

    public void initData(){
        storage.add(new Cards("00001", "debito", new BigDecimal(10000000.0),BigDecimal.ZERO,new BigDecimal(100000000.0)));
        storage.add(new Cards("00002", "credito", new BigDecimal(20000000.0),BigDecimal.ZERO,new BigDecimal(200000000.0)));
        storage.add(new Cards("00003", "debito", new BigDecimal(30000000.0),BigDecimal.ZERO,new BigDecimal(300000000.0)));
        storage.add(new Cards("00004", "credito", new BigDecimal(40000000.0),BigDecimal.ZERO,new BigDecimal(400000000.0)));
        storage.add(new Cards("00005", "debito", new BigDecimal(50000000.0),BigDecimal.ZERO,new BigDecimal(500000000.0)));
        storage.add(new Cards("00006", "credito", new BigDecimal(60000000.0),BigDecimal.ZERO,new BigDecimal(600000000.0)));
        storage.add(new Cards("00007", "debito", new BigDecimal(70000000.0),BigDecimal.ZERO,new BigDecimal(700000000.0)));
        storage.add(new Cards("00008", "credito", new BigDecimal(80000000.0),BigDecimal.ZERO,new BigDecimal(800000000.0)));
        storage.add(new Cards("00009", "debito", new BigDecimal(90000000.0),BigDecimal.ZERO,new BigDecimal(900000000.0)));
        storage.add(new Cards("00010", "credito", new BigDecimal(100000000.0),BigDecimal.ZERO,new BigDecimal(1000000000.0)));
    }
    

    public Cards save(Cards card){
        if(card == null || card.getCardNumber() == null){
            throw new IllegalArgumentException("NumberCard no puede esta vacio");
        }

        storage.removeIf(a -> a.getCardNumber().equals(card.getCardNumber()));
        storage.add(card);
        return card;
    }

    public Optional<Cards> findById(String numberCard){
        if(numberCard == null ) return Optional.empty();
        return storage.stream().filter(a -> numberCard.equals(a.getCardNumber())).findFirst();
    }

    public List<Cards> findAll(){
        return new ArrayList<>(storage);
    }

    public boolean deleteById(String numberCard){
        return findById(numberCard).map(storage::remove).orElse(false);
    }

    public boolean existsById(String numbercard){
        return storage.stream().anyMatch(a -> numbercard != null && numbercard.equals(a.getCardNumber()) );
    }
}
