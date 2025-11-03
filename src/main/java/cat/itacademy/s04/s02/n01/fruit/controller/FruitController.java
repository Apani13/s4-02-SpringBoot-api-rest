package cat.itacademy.s04.s02.n01.fruit.controller;

import cat.itacademy.s04.s02.n01.fruit.dto.FruitRequestDTO;
import cat.itacademy.s04.s02.n01.fruit.dto.FruitResponseDTO;
import cat.itacademy.s04.s02.n01.fruit.service.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/fruits")
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }


    @PostMapping
    public ResponseEntity<FruitResponseDTO> create(@Valid @RequestBody FruitRequestDTO request,
                                                   UriComponentsBuilder uriBuilder) {

        FruitResponseDTO created = fruitService.createFruit(request);

        URI location = uriBuilder
                .path("/fruits/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }


    @GetMapping
    public ResponseEntity<List<FruitResponseDTO>> getAll() {
        List<FruitResponseDTO> fruits = fruitService.getAllFruits();
        return ResponseEntity.ok(fruits); // 200
    }


    @GetMapping("/{id}")
    public ResponseEntity<FruitResponseDTO> getById(@PathVariable Long id) {
        FruitResponseDTO fruit = fruitService.getFruitById(id);
        return ResponseEntity.ok(fruit);
    }


    @PutMapping("/{id}")
    public ResponseEntity<FruitResponseDTO> update(@PathVariable Long id,
                                                   @Valid @RequestBody FruitRequestDTO request) {
        FruitResponseDTO updated = fruitService.updateFruit(id, request);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fruitService.deleteFruit(id);
        return ResponseEntity.noContent().build();
    }
}

