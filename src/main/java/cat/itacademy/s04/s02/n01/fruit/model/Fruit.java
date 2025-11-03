package cat.itacademy.s04.s02.n01.fruit.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fruit")
public class Fruit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int weightInKilos;


    protected Fruit() {}


    public Fruit(Long id, String name, int weightInKilos) {
        this.id = id;
        this.name = name;
        this.weightInKilos = weightInKilos;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getWeightInKilos() { return weightInKilos; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setWeightInKilos(int weightInKilos) { this.weightInKilos = weightInKilos; }
}
