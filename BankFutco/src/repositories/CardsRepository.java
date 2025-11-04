package repositories;

import java.math.BigDecimal;
import java.util.*;
import model.Cards;

public class CardsRepository {
    private final List<Cards> storage = new ArrayList<>();

    public CardsRepository() {
		initData();
	}

	private void initData() {
		// 10 registros iniciales (accountNumber únicos)
		storage.add(new Cards("001","credito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("002","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("003","credito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("004","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("005","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("006","credito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("007","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("008","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("009","credito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));
		storage.add(new Cards("010","Debito",new BigDecimal(100000.0),BigDecimal.ZERO,new BigDecimal(1000000.0)));


	}

	
	public Cards save(Cards cards) {
		if (cards == null || cards.getCardNumber() == null) {
			throw new IllegalArgumentException("Account o accountNumber no puede ser null");
		}
		storage.removeIf(a -> a.getCardNumber().equals(cards.getCardNumber()));
            storage.add(cards);
        return cards;
	}

	public Optional<Cards> findById(String cardsnumber) {
		if (cardsnumber == null) return Optional.empty();
		return storage.stream().filter(a-> cardsnumber.equals(a.getCardNumber())).findFirst();
	}

	public List<Cards> findAll() {
		return new ArrayList<>(storage);
	}

	public boolean deleteById(String cardsnumber) {
		return findById(cardsnumber).map(storage::remove).orElse(false);
	}

	public boolean existsById(String cardsnumber) {
		return storage.stream().anyMatch(a -> cardsnumber != null && cardsnumber.equals(a.getCardNumber()));
	}
}


