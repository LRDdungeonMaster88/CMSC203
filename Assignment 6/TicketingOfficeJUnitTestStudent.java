/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the TicketingOffice class.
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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTestStudent {

    private TicketingOffice building;

    @BeforeEach
    void setUp() {
        building = new TicketingOffice("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", building.getColor());
        assertEquals(100.0, building.getLength(), 0.001);
        assertEquals(50.0, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
    }

    @Test
    void testSetSize() {
        building.setSize(80.5, 40.25);
        assertEquals(80.5, building.getLength(), 0.001);
        assertEquals(40.25, building.getWidth(), 0.001);
    }

    @Test
    void testSetSizeZeroBoundary() {
        building.setSize(0, 0);
        assertEquals(0.0, building.getLength(), 0.001);
        assertEquals(0.0, building.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        building.setColor("Red");
        assertEquals("Red", building.getColor());
    }

    @Test
    void testSetBuildingType() {
        building.setBuildingType("Custom");
        assertEquals("Custom", building.getBuildingType());
    }

    @Test
    void testToString() {
        String text = building.toString();
        assertTrue(text.contains("Ticketing Office"));
        assertTrue(text.contains("Blue"));
        assertTrue(text.contains("100.0"));
        assertTrue(text.contains("50.0"));
    }
}
