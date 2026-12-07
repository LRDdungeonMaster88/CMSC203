/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Horse is an Animal implementation with name, age, species and color.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */
import java.util.Objects;

/**
 * Represents a circus Horse.
 */
public class Horse implements Animal {
    // Instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    /**
     * Creates a Horse.
     * @param name the animal name
     * @param age the animal age
     * @param species the species
     * @param color the color
     */
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the Horse gallops across the ring.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " the Horse neighs: Neigh!.");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object obj) {
        // Check for reference equality
        if (this == obj) {
            return true;
        }
        // Check for null or different class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // Compare fields for logical equality
        Horse other = (Horse) obj;
        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
    public String toString() {
        return String.format("Horse [Name: %s, Age: %d, Species: %s, Color: %s]",
                name, age, species, color);
    }
}
