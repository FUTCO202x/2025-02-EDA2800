package repositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Loans;



public class LoansRepository {
      private final List<Loans> storage = new ArrayList<>();

    public LoansRepository() {
		initData();
	}

	private void initData() {
		// 10 registros iniciales (accountNumber únicos)
		storage.add(new Loans(LocalDate.of(2025, 1, 12),"personal",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 2, 18),"vehiculo",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 3, 22),"personal",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 4, 10),"casa",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 5, 9),"vehiculo",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 6, 21),"personal",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 7, 7),"casa",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 8, 11),"vehiculo",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 9, 13),"personal",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		storage.add(new Loans(LocalDate.of(2025, 12, 2),"casa",new BigDecimal(500000.0),new BigDecimal(10000.0),new BigDecimal(400000.0)));
		
	}

	
	public Loans save(Loans loans) {
		if (loans == null || loans.getDate() == null) {
			throw new IllegalArgumentException("date no puede ser null");
		}
		storage.removeIf(a -> a.getDate().equals(loans.getDate()));
            storage.add(loans);
        return loans;
	}

	public Optional<Loans> findById(LocalDate date) {
		if (date == null) return Optional.empty();
		return storage.stream().filter(a-> date.equals(a.getDate())).findFirst();
	}

	public List<Loans> findAll() {
		return new ArrayList<>(storage);
	}

	public boolean deleteById(LocalDate date) {
		return findById(date).map(storage::remove).orElse(false);
	}

	public boolean existsById(LocalDate date) {
		return storage.stream().anyMatch(a -> date != null && date.equals(a.getDate()));
	}
}
