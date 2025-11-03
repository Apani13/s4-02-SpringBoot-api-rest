package cat.itacademy.s04.s02.n01.fruit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class FruitRequestDTO {

    @NotBlank(message = "Name is required and cannot be blank")
    private String name;

    @Positive(message = "Weight must be a positive number")
    private int weightInKilos;


    public FruitRequestDTO() {}


    public FruitRequestDTO(String name, int weightInKilos) {
        this.name = name;
        this.weightInKilos = weightInKilos;
    }


    public String getName() {
        return name;
    }

    public int getWeightInKilos() {
        return weightInKilos;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setWeightInKilos(int weightInKilos) {
        this.weightInKilos = weightInKilos;
    }
}


