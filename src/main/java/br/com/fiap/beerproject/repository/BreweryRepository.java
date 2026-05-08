package br.com.fiap.beerproject.repository;

import br.com.fiap.beerproject.entity.Brewery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BreweryRepository extends JpaRepository<Brewery, Long> {

    boolean existsByName(String name);
}
