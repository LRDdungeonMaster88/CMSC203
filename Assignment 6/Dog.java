/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Dog is an Animal implementation with name, age, species and color.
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
 * Represents a circus Dog.
 */
public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    /**
     * Creates a Dog.
     * @param name the animal name
     * @param age the animal age
     * @param species the species
     * @param color the color
     */
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " the Dog runs on four legs.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " the Dog barks: Woof! Woof!.");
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
    public Object clone() {
        try {
            // Fields are Strings (immutable) and an int, so a shallow copy is sufficient
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Dog is Cloneable, so this cannot happen", e);
        }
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
        Dog other = (Dog) obj;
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
        return String.format("Dog [Name: %s, Age: %d, Species: %s, Color: %s]",
                name, age, species, color);
    }
}
