/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Circus data manager class.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CircusJUnitTestStudent {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    /** Runs a task and returns what it printed to System.out. */
    private String capture(Runnable task) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            task.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    private void addSampleAnimals() {
        circus.addAnimal(new Dog("Shila", 7, "Retriever", "Brown"));
        circus.addAnimal(new Bird("Alice", 2, "Canary", "Yellow"));
        circus.addAnimal(new Lion("Simba", 5, "Panthera leo", "Golden"));
        circus.addAnimal(new Horse("Bella", 4, "Mustang", "Black"));
    }

    @Test
    void testNewCircusIsEmpty() {
        assertTrue(circus.getAnimals().isEmpty());
        assertTrue(circus.getPersons().isEmpty());
        assertTrue(circus.getBuildings().isEmpty());
    }

    @Test
    void testAddAnimal() {
        circus.addAnimal(new Dog("Shila", 3, "Retriever", "Brown"));
        assertEquals(1, circus.getAnimals().size());
        assertEquals("Shila", circus.getAnimals().get(0).getName());
    }

    @Test
    void testAddNullAnimalIgnored() {
        circus.addAnimal(null);
        assertEquals(0, circus.getAnimals().size());
    }

    @Test
    void testAddPerson() {
        circus.addPerson(new Clerk("John", 35, 10, "Office Manager"));
        circus.addPerson(new Acrobatic("Mike", 30, 8, "Trapeze"));
        assertEquals(2, circus.getPersons().size());
        assertTrue(circus.getPersons().get(0) instanceof Clerk);
        assertTrue(circus.getPersons().get(1) instanceof Acrobatic);
    }

    @Test
    void testAddBuilding() {
        circus.addBuilding(new Arena("Blue", 100, 50));
        circus.addBuilding(new TicketingOffice("Red", 10, 5));
        assertEquals(2, circus.getBuildings().size());
        assertEquals("Arena", circus.getBuildings().get(0).getBuildingType());
    }

    @Test
    void testDisplayAnimals() {
        addSampleAnimals();
        String out = capture(() -> circus.displayAllAnimals());
        assertTrue(out.contains("Shila"));
        assertTrue(out.contains("Simba"));
    }

    @Test
    void testDisplayEmptyLists() {
        assertTrue(capture(() -> circus.displayAllAnimals()).contains("No animals"));
        assertTrue(capture(() -> circus.displayAllPersons()).contains("No persons"));
        assertTrue(capture(() -> circus.displayAllBuildings()).contains("No buildings"));
    }

    @Test
    void testDisplayPersonsAndBuildings() {
        circus.addPerson(new Clerk("John", 35, 10, "Office Manager"));
        circus.addBuilding(new Arena("Blue", 100, 50));
        assertTrue(capture(() -> circus.displayAllPersons()).contains("John"));
        assertTrue(capture(() -> circus.displayAllBuildings()).contains("Blue"));
    }

    @Test
    void testSortAnimalsByAge() {
        addSampleAnimals();
        circus.sortAnimalsByAge();
        int[] expected = {2, 4, 5, 7};
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], circus.getAnimals().get(i).getAge());
        }
    }

    @Test
    void testSortAnimalsByName() {
        addSampleAnimals();
        circus.sortAnimalsByName();
        String[] expected = {"Alice", "Bella", "Shila", "Simba"};
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], circus.getAnimals().get(i).getName());
        }
    }

    @Test
    void testSortEmptyAndSingleElement() {
        circus.sortAnimalsByAge();
        circus.sortAnimalsByName();
        assertEquals(0, circus.getAnimals().size());
        circus.addAnimal(new Dog("Solo", 1, "Mutt", "Tan"));
        circus.sortAnimalsByAge();
        circus.sortAnimalsByName();
        assertEquals("Solo", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSortAlreadySortedAndDuplicates() {
        circus.addAnimal(new Dog("A", 1, "x", "y"));
        circus.addAnimal(new Dog("B", 1, "x", "y"));
        circus.addAnimal(new Dog("C", 2, "x", "y"));
        circus.sortAnimalsByAge();
        assertEquals("A", circus.getAnimals().get(0).getName());
        assertEquals("C", circus.getAnimals().get(2).getName());
    }

    @Test
    void testSearchAnimalFound() {
        addSampleAnimals();
        String out = capture(() -> circus.searchAnimalByName("Simba"));
        assertTrue(out.contains("Animal found"));
        assertTrue(out.contains("Simba"));
    }

    @Test
    void testSearchIsCaseInsensitive() {
        addSampleAnimals();
        assertTrue(capture(() -> circus.searchAnimalByName("sImBa")).contains("Simba"));
    }

    @Test
    void testSearchAnimalNotFound() {
        addSampleAnimals();
        assertTrue(capture(() -> circus.searchAnimalByName("Nobody")).contains("not found"));
    }
}
