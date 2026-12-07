/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Lion class.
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

public class LionJUnitTestStudent {

    private Lion animal;

    @BeforeEach
    void setUp() {
        animal = new Lion("Simba", 6, "Panthera leo", "Golden");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Simba", animal.getName());
        assertEquals(6, animal.getAge());
    }

    @Test
    void testBoundaryAgeZero() {
        Lion baby = new Lion("Simba", 0, "Panthera leo", "Golden");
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
        assertTrue(output.contains("Simba"));
        assertTrue(output.contains("prowls"));
        assertTrue(output.contains("ROAR"));
    }

    @Test
    void testEqualsSameFields() {
        assertEquals(animal, new Lion("Simba", 6, "Panthera leo", "Golden"));
        assertEquals(animal.hashCode(), new Lion("Simba", 6, "Panthera leo", "Golden").hashCode());
    }

    @Test
    void testEqualsSameReference() {
        assertEquals(animal, animal);
    }

    @Test
    void testNotEqualsDifferentFields() {
        assertNotEquals(animal, new Lion("Other", 6, "Panthera leo", "Golden"));
        assertNotEquals(animal, new Lion("Simba", 6 + 1, "Panthera leo", "Golden"));
        assertNotEquals(animal, new Lion("Simba", 6, "Other", "Golden"));
        assertNotEquals(animal, new Lion("Simba", 6, "Panthera leo", "Other"));
    }

    @Test
    void testNotEqualsNullAndOtherClass() {
        assertNotEquals(null, animal);
        assertNotEquals("not an animal", animal);
    }

    @Test
    void testToStringContainsAllFields() {
        String text = animal.toString();
        assertTrue(text.contains("Simba"));
        assertTrue(text.contains("6"));
        assertTrue(text.contains("Panthera leo"));
        assertTrue(text.contains("Golden"));
    }
}
