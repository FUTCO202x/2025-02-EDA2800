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

        storage.add(new Cards("00001", "DEBITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00002", "CREDITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00003", "DEBITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00004", "CREDITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00005", "DEBITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00006", "CREDITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00007", "DEBITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00008", "CREDITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
        storage.add(new Cards("00009", "DEBITO", new BigDecimal(100000.0), BigDecimal.ZERO, new BigDecimal(24.0)));
    }

    public Cards save(Cards cards){
        if (cards == null || cards.getCardNumber() == null) {
            throw new IllegalArgumentException("el numero de la maldita no puede estar vacio hp");
        }
    
        storage.removeIf(a -> a.getCardNumber().equals(cards.getCardNumber()));
            storage.add(cards);
        return cards;
    }

    public Optional<Cards> findById(String CardsNumber) {
		if (CardsNumber == null) return Optional.empty();
		return storage.stream().filter(a -> CardsNumber.equals(a.getCardNumber())).findFirst();
	}

	public List<Cards> findAll() {
		return new ArrayList<>(storage);
	}

	public boolean deleteById(String cardsNumber) {
		return findById(cardsNumber).map(storage::remove).orElse(false);
	}

	public boolean existsById(String cardsNumber) {
		return storage.stream().anyMatch(a -> cardsNumber != null && cardsNumber.equals(a.getCardNumber()));
	}
}
