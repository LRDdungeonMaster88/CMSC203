/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Horse class.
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

public class HorseJUnitTestStudent {

    private Horse animal;

    @BeforeEach
    void setUp() {
        animal = new Horse("Spirit", 4, "Mustang", "Brown");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Spirit", animal.getName());
        assertEquals(4, animal.getAge());
    }

    @Test
    void testBoundaryAgeZero() {
        Horse baby = new Horse("Spirit", 0, "Mustang", "Brown");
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
        assertTrue(output.contains("Spirit"));
        assertTrue(output.contains("gallops"));
        assertTrue(output.contains("Neigh"));
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Horse("Spirit", 4, "Mustang", "Brown"));
        assertEquals(animal.hashCode(), new Horse("Spirit", 4, "Mustang", "Brown").hashCode());
    }

    @Test
    void testEqualsSameReference() {
        assertEquals(animal, animal);
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Horse("Other", 4, "Mustang", "Brown"));
        assertNotEquals(animal, new Horse("Spirit", 4 + 1, "Mustang", "Brown"));
        assertNotEquals(animal, new Horse("Spirit", 4, "Other", "Brown"));
        assertNotEquals(animal, new Horse("Spirit", 4, "Mustang", "Other"));
    }

    @Test
    void testNotEqualsNullAndOtherClass() {
        assertNotEquals(null, animal);
        assertNotEquals("not an animal", animal);
    }

    @Test
    void testToStringContainsAllFields() {
        String text = animal.toString();
        assertTrue(text.contains("Spirit"));
        assertTrue(text.contains("4"));
        assertTrue(text.contains("Mustang"));
        assertTrue(text.contains("Brown"));
    }
}
