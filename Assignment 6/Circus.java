/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Circus manages typed lists of animals, persons and buildings,
 *              and supports sorting (selection sort) and searching animals.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */
import java.util.ArrayList;
import java.util.List;

/**
 * Data manager for Bob's Circus (aggregates animals, persons and buildings).
 */
public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    /** Creates an empty circus. */
    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }

    // Add building
    /** @param building the building to add (null is ignored) */
    public void addBuilding(Building building) {
        if (building != null) {
            buildings.add(building);
        }
    }

    // Display building
    /** Prints every building using its toString(). */
    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings to display.");
            return;
        }
        for (Building b : buildings) {
            System.out.println(b);
            System.out.println();
        }
    }

    // Add person
    /** @param person the person to add (null is ignored) */
    public void addPerson(Person person) {
        if (person != null) {
            persons.add(person);
        }
    }

    // Display person
    /** Prints every person using its toString(). */
    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons to display.");
            return;
        }
        for (Person p : persons) {
            System.out.println(p);
            System.out.println();
        }
    }

    // Add animal
    /** @param animal the animal to add (null is ignored) */
    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
        }
    }

    /** @return the list of animals */
    public List<Animal> getAnimals() {
        return animals;
    }

    /** @return the list of persons */
    public List<Person> getPersons() {
        return persons;
    }

    /** @return the list of buildings */
    public List<Building> getBuildings() {
        return buildings;
    }

    // Display animal using toString() method
    /** Prints every animal using its toString(). */
    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals to display.");
            return;
        }
        for (Animal a : animals) {
            System.out.println(a);
            System.out.println();
        }
    }

    // Selection sort to sort animals by age (ascending)
    /** Sorts animals by age, youngest first, using selection sort. */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // Selection sort to sort animals by name (alphabetical, case-insensitive)
    /** Sorts animals by name A-Z (ignoring case) using selection sort. */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(
                        animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // Search for an animal by name (sequential search, case-insensitive)
    /**
     * Searches animals by name and prints each match (or a not-found message).
     * @param name the name to look for
     */
    public void searchAnimalByName(String name) {
        boolean found = false;
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name == null ? "" : name.trim())) {
                if (!found) {
                    System.out.println("Animal found:");
                }
                System.out.println(a);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Animal not found.");
        }
    }

    /** Swaps two animals in the list. */
    private void swap(int i, int j) {
        if (i != j) {
            Animal temp = animals.get(i);
            animals.set(i, animals.get(j));
            animals.set(j, temp);
        }
    }
}
