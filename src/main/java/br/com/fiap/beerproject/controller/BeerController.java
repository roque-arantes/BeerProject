package br.com.fiap.beerproject.controller;

import br.com.fiap.beerproject.entity.Beer;
import br.com.fiap.beerproject.service.BeerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beers")
@Tag(name = "Cervejas", description = "Gerenciamento de cervejas artesanais")
public class BeerController {

    private final BeerService beerService;

    public BeerController(BeerService beerService) {
        this.beerService = beerService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as cervejas")
    public ResponseEntity<List<Beer>> findAll() {
        return ResponseEntity.ok(beerService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma cerveja pelo ID")
    public ResponseEntity<Beer> findById(@PathVariable Long id) {
        return ResponseEntity.ok(beerService.findById(id));
    }

    @GetMapping("/brewery/{id}")
    @Operation(summary = "Lista todas as cervejas de uma cervejaria específica")
    public ResponseEntity<List<Beer>> findByBrewery(@PathVariable Long id) {
        return ResponseEntity.ok(beerService.findByBreweryId(id));
    }

    @PostMapping
    @Operation(summary = "Cadastra uma nova cerveja")
    public ResponseEntity<Beer> save(@RequestBody Beer beer) {
        Beer saved = beerService.save(beer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de uma cerveja")
    public ResponseEntity<Beer> update(@PathVariable Long id, @RequestBody Beer beer) {
        return ResponseEntity.ok(beerService.update(id, beer));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma cerveja pelo ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        beerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
