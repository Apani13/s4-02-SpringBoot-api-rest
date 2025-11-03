package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.dto.FruitRequestDTO;
import cat.itacademy.s04.s02.n01.fruit.dto.FruitResponseDTO;
import cat.itacademy.s04.s02.n01.fruit.exception.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FruitService {

    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }


    @Transactional
    public FruitResponseDTO createFruit(FruitRequestDTO dto) {
        Fruit toSave = new Fruit(null, dto.getName(), dto.getWeightInKilos());
        Fruit saved = fruitRepository.save(toSave);
        return toResponse(saved);
    }


    @Transactional(readOnly = true)
    public List<FruitResponseDTO> getAllFruits() {
        return fruitRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public FruitResponseDTO getFruitById(Long id) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));
        return toResponse(fruit);
    }


    @Transactional
    public FruitResponseDTO updateFruit(Long id, FruitRequestDTO dto) {
        Fruit existing = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        existing.setName(dto.getName());
        existing.setWeightInKilos(dto.getWeightInKilos());

        Fruit updated = fruitRepository.save(existing);
        return toResponse(updated);
    }


    @Transactional
    public void deleteFruit(Long id) {
        if (!fruitRepository.existsById(id)) {
            throw new FruitNotFoundException(id);
        }
        fruitRepository.deleteById(id);
    }

    private FruitResponseDTO toResponse(Fruit fruit) {
        return new FruitResponseDTO(
                fruit.getId(),
                fruit.getName(),
                fruit.getWeightInKilos()
        );
    }
}

