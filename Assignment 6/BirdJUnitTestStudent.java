/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Bird class.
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

public class BirdJUnitTestStudent {

    private Bird animal;

    @BeforeEach
    void setUp() {
        animal = new Bird("Tweety", 2, "Canary", "Yellow");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Tweety", animal.getName());
        assertEquals(2, animal.getAge());
    }

    @Test
    void testBoundaryAgeZero() {
        Bird baby = new Bird("Tweety", 0, "Canary", "Yellow");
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
        assertTrue(output.contains("Tweety"));
        assertTrue(output.contains("flies"));
        assertTrue(output.contains("Tweet"));
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Bird("Tweety", 2, "Canary", "Yellow"));
        assertEquals(animal.hashCode(), new Bird("Tweety", 2, "Canary", "Yellow").hashCode());
    }

    @Test
    void testEqualsSameReference() {
        assertEquals(animal, animal);
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Bird("Other", 2, "Canary", "Yellow"));
        assertNotEquals(animal, new Bird("Tweety", 2 + 1, "Canary", "Yellow"));
        assertNotEquals(animal, new Bird("Tweety", 2, "Other", "Yellow"));
        assertNotEquals(animal, new Bird("Tweety", 2, "Canary", "Other"));
    }

    @Test
    void testNotEqualsNullAndOtherClass() {
        assertNotEquals(null, animal);
        assertNotEquals("not an animal", animal);
    }

    @Test
    void testToStringContainsAllFields() {
        String text = animal.toString();
        assertTrue(text.contains("Tweety"));
        assertTrue(text.contains("2"));
        assertTrue(text.contains("Canary"));
        assertTrue(text.contains("Yellow"));
    }
}
