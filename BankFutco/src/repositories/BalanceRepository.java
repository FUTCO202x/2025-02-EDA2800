package repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Balance;


public class BalanceRepository {
     private final List<Balance> storage = new ArrayList<>();

    public BalanceRepository() {
		initData();
	}

	private void initData() {
		// 10 registros iniciales (accountNumber únicos)
		storage.add(new Balance(LocalDate.of(2024, 1, 10),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 2, 17),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 3, 22),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 4, 2),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 5, 9),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 6, 18),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 7, 20),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 8, 16),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 9, 1),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));
		storage.add(new Balance(LocalDate.of(2024, 10, 7),"este es su balance de esta fecha",new BigDecimal(500000.0),BigDecimal.ONE,new BigDecimal(10)));


	}

	
	public Balance save(Balance balance) {
		if (balance == null || balance.getDate() == null) {
			throw new IllegalArgumentException("date no puede ser null");
		}
		storage.removeIf(a -> a.getDate().equals(balance.getDate()));
            storage.add(balance);
        return balance;
	}

	public Optional<Balance> findById(LocalDate date) {
		if (date == null) return Optional.empty();
		return storage.stream().filter(a-> date.equals(a.getDate())).findFirst();
	}

	public List<Balance> findAll() {
		return new ArrayList<>(storage);
	}

	public boolean deleteById(LocalDate date) {
		return findById(date).map(storage::remove).orElse(false);
	}

	public boolean existsById(LocalDate date) {
		return storage.stream().anyMatch(a -> date != null && date.equals(a.getDate()));
	}
}
