package br.com.fiap.beerproject.service;

import br.com.fiap.beerproject.entity.Brewery;
import br.com.fiap.beerproject.exception.NotFoundException;
import br.com.fiap.beerproject.repository.BreweryRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BreweryService {

    private final BreweryRepository breweryRepository;

    public BreweryService(BreweryRepository breweryRepository) {
        this.breweryRepository = breweryRepository;
    }

    // --- Leituras ---

    @Cacheable("breweries")
    public List<Brewery> findAll(){
        return breweryRepository.findAll();
    }

    @Cacheable(value = "brewery", key = "#id")
    public Brewery findById(Long id){
        return breweryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cervejaria não encontrada. ID: " + id));
    }

    // --- Escritas ---

    @CacheEvict(value = {"breweries", "brewery"}, allEntries = true)
    public Brewery save(Brewery brewery) {
        return breweryRepository.save(brewery);
    }

    @CacheEvict(value = {"breweries", "brewery"}, allEntries = true)
    public Brewery update(Long id, Brewery breweryData) {
        Brewery existing = findById(id);
        existing.setName(breweryData.getName());
        existing.setCountry(breweryData.getCountry());
        return breweryRepository.save(existing);
    }

    @CacheEvict(value = {"breweries", "brewery"}, allEntries = true)
    public void delete(Long id) {
        findById(id); // valida se existe antes de deletar
        breweryRepository.deleteById(id);
    }
}
