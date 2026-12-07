/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Dog class.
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

public class DogJUnitTestStudent {

    private Dog animal;

    @BeforeEach
    void setUp() {
        animal = new Dog("Buddy", 5, "Labrador", "Brown");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Buddy", animal.getName());
        assertEquals(5, animal.getAge());
    }

    @Test
    void testBoundaryAgeZero() {
        Dog baby = new Dog("Buddy", 0, "Labrador", "Brown");
        assertEquals(0, baby.getAge());
    }

    @Test
    void testMoveAndMakeSoundPrintOutput() {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            animal.move();
            animal.makeSound();
        } finally {
            System.setOut(original);
        }
        String output = buffer.toString();
        assertTrue(output.contains("Buddy"));
        assertTrue(output.contains("runs on four legs"));
        assertTrue(output.contains("Woof"));
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Dog("Buddy", 5, "Labrador", "Brown"));
        assertEquals(animal.hashCode(), new Dog("Buddy", 5, "Labrador", "Brown").hashCode());
    }

    @Test
    void testEqualsSameReference() {
        assertEquals(animal, animal);
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Dog("Other", 5, "Labrador", "Brown"));
        assertNotEquals(animal, new Dog("Buddy", 5 + 1, "Labrador", "Brown"));
        assertNotEquals(animal, new Dog("Buddy", 5, "Other", "Brown"));
        assertNotEquals(animal, new Dog("Buddy", 5, "Labrador", "Other"));
    }

    @Test
    void testNotEqualsNullAndOtherClass() {
        assertNotEquals(null, animal);
        assertNotEquals("not an animal", animal);
    }

    @Test
    void testToStringContainsAllFields() {
        String text = animal.toString();
        assertTrue(text.contains("Buddy"));
        assertTrue(text.contains("5"));
        assertTrue(text.contains("Labrador"));
        assertTrue(text.contains("Brown"));
    }

    @Test
    void testCloneProducesEqualButDistinctObject() {
        Dog copy = (Dog) animal.clone();
        assertNotSame(animal, copy);
        assertEquals(animal, copy);
        assertEquals("Buddy", copy.getName());
    }
}
