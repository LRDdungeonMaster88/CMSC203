/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the Acrobatic class.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTestStudent {

    @Test
    void testConstructorAndGetters() {
        Acrobatic p = new Acrobatic("Mike Bell", 30, 8, "Trapeze Artist");
        assertEquals("Mike Bell", p.getName());
        assertEquals(30, p.getAge());
        assertEquals(8, p.getYearsWorked());
        assertEquals("Trapeze Artist", p.getJob());
    }

    @Test
    void testIsAPerson() {
        Person p = new Acrobatic("Ann", 22, 0, "Helper");
        assertEquals(0, p.getYearsWorked());
        assertTrue(p instanceof Person);
    }

    @Test
    void testToString() {
        Acrobatic p = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
        assertEquals("Name: Alice Brown\nAge: 35\nYears Worked: 12\nJob: Fire Breather",
                p.toString());
    }
}
