package br.com.fiap.beerproject.service;

import br.com.fiap.beerproject.entity.Beer;
import br.com.fiap.beerproject.entity.Brewery;
import br.com.fiap.beerproject.exception.BadRequestException;
import br.com.fiap.beerproject.exception.NotFoundException;
import br.com.fiap.beerproject.repository.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeerService {

    private final BeerRepository beerRepository;
    private final BreweryService breweryService;

    // ─── LEITURAS (com cache) ───────────────────────────────────────────────

    @Cacheable("beers")
    public List<Beer> findAll() {
        return beerRepository.findAll();
    }

    @Cacheable(value = "beer", key = "#id")
    public Beer findById(Long id) {
        return beerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cerveja não encontrada. ID: " + id));
    }

    // Cache separado para cervejas por cervejaria
    @Cacheable(value = "beersByBrewery", key = "#breweryId")
    public List<Beer> findByBreweryId(Long breweryId) {
        // Valida se a cervejaria existe antes de buscar as cervejas
        breweryService.findById(breweryId);
        return beerRepository.findByBreweryId(breweryId);
    }

    // ─── ESCRITAS (invalidam o cache) ──────────────────────────────────────

    @CacheEvict(value = {"beers", "beer", "beersByBrewery"}, allEntries = true)
    public Beer save(Beer beer) {
        if (beer.getBrewery() == null || beer.getBrewery().getId() == null) {
            throw new BadRequestException("É obrigatório informar a cervejaria (brewery.id).");
        }
        // Valida se a cervejaria informada existe
        Brewery brewery = breweryService.findById(beer.getBrewery().getId());
        beer.setBrewery(brewery);
        return beerRepository.save(beer);
    }

    @CacheEvict(value = {"beers", "beer", "beersByBrewery"}, allEntries = true)
    public Beer update(Long id, Beer beerData) {
        Beer existing = findById(id);
        existing.setName(beerData.getName());
        existing.setDescription(beerData.getDescription());
        existing.setAlcoholContent(beerData.getAlcoholContent());
        existing.setHarmonization(beerData.getHarmonization());

        // Atualiza a cervejaria se informada
        if (beerData.getBrewery() != null && beerData.getBrewery().getId() != null) {
            Brewery brewery = breweryService.findById(beerData.getBrewery().getId());
            existing.setBrewery(brewery);
        }

        return beerRepository.save(existing);
    }

    @CacheEvict(value = {"beers", "beer", "beersByBrewery"}, allEntries = true)
    public void delete(Long id) {
        findById(id); // valida se existe antes de deletar
        beerRepository.deleteById(id);
    }
}
