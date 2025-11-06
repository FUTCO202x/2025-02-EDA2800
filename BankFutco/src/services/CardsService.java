package services;

import java.util.List;
import java.util.Optional;
import model.Cards;
import repositories.CardsRepository;

public class CardsService {
    private final CardsRepository repository;

    public CardsService() {
        this(new CardsRepository());
    }

    public CardsService(CardsRepository repository) {
        this.repository = repository;
    }

    public Cards save(Cards card) {
        return repository.save(card);
    }

    public Optional<Cards> findById(String cardNumber) {
        return repository.findById(cardNumber);
    }

    public List<Cards> findAll() {
        return repository.findAll();
    }

    public boolean deleteById(String cardNumber) {
        return repository.deleteById(cardNumber);
    }
}