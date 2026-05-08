package br.com.fiap.beerproject.data;

import br.com.fiap.beerproject.entity.Beer;
import br.com.fiap.beerproject.entity.Brewery;
import br.com.fiap.beerproject.repository.BeerRepository;
import br.com.fiap.beerproject.repository.BreweryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MockDataConfig {

    @Bean
    CommandLineRunner seedMockData(BreweryRepository breweryRepository, BeerRepository beerRepository) {
        return args -> {
            if (breweryRepository.count() > 0 || beerRepository.count() > 0) {
                return;
            }

            Brewery serraAlta = breweryRepository.save(Brewery.builder()
                    .name("Serra Alta")
                    .country("Brasil")
                    .build());

            Brewery rioNegro = breweryRepository.save(Brewery.builder()
                    .name("Rio Negro")
                    .country("Brasil")
                    .build());

            Brewery valeVerde = breweryRepository.save(Brewery.builder()
                    .name("Vale Verde")
                    .country("Brasil")
                    .build());

            beerRepository.saveAll(List.of(
                    Beer.builder()
                            .name("Primavera IPA")
                            .description("IPA cítrica e refrescante")
                            .alcoholContent(6.5)
                            .harmonization("Frango grelhado, queijos")
                            .brewery(serraAlta)
                            .build(),
                    Beer.builder()
                            .name("Noite Stout")
                            .description("Stout escura com notas de café")
                            .alcoholContent(7.2)
                            .harmonization("Chocolate amargo, carne")
                            .brewery(rioNegro)
                            .build(),
                    Beer.builder()
                            .name("Lager do Sol")
                            .description("Lager leve para dias quentes")
                            .alcoholContent(4.8)
                            .harmonization("Petiscos, saladas leves")
                            .brewery(valeVerde)
                            .build()
            ));
        };
    }
}
