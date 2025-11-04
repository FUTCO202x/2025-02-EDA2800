package services;

import java.util.List;
import java.util.Optional;


import model.Cards;
import repositories.CardsRepository;

public class CardsService implements ICardsService {
	private final CardsRepository repository;

	// Constructor por defecto: crea e inyecta el repositorio
	public CardsService() {
		this(new CardsRepository());
	}

	// Constructor para inyección
	public CardsService(CardsRepository repository) {
		this.repository = repository;
	}

	@Override
    public Cards save(Cards cards) {
       return repository.save(cards);
    }

	@Override
	public Optional<Cards> findById(String cards) {
		return repository.findById(cards);
	}

	@Override
	public List<Cards> findAll() {
		return repository.findAll();
	}

	@Override
	public boolean deleteById(String cards) {
		return repository.deleteById(cards);
	}
}


