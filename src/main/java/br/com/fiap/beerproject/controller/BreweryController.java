package br.com.fiap.beerproject.controller;

import br.com.fiap.beerproject.entity.Brewery;
import br.com.fiap.beerproject.service.BreweryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/breweries")
@Tag(name = "Cervejarias", description = "Gerenciamento de cervejarias")
public class BreweryController {

    private final BreweryService breweryService;

    public BreweryController(BreweryService breweryService) {
        this.breweryService = breweryService;
    }

    @GetMapping
    // @Operation descreve o endpoint no Swagger UI
    @Operation(summary = "Lista todas as cervejarias")
    public ResponseEntity<List<Brewery>> findAll() {
        return ResponseEntity.ok(breweryService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma cervejaria pelo ID")
    public ResponseEntity<Brewery> findById(@PathVariable Long id) {
        return ResponseEntity.ok(breweryService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Cadastra uma nova cervejaria")
    public ResponseEntity<Brewery> save(@RequestBody Brewery brewery) {
        Brewery saved = breweryService.save(brewery);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de uma cervejaria")
    public ResponseEntity<Brewery> update(@PathVariable Long id, @RequestBody Brewery brewery) {
        return ResponseEntity.ok(breweryService.update(id, brewery));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma cervejaria pelo ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        breweryService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
