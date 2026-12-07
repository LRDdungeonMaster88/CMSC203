/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Student JUnit tests for the CircusDriverApp support classes (DayOfWeek, exception, ticket math, circus use).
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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.InputMismatchException;
import org.junit.jupiter.api.Test;

public class CircusDriverAppJUnitTestStudent {

    /** Runs the real application with scripted keyboard input and returns its output. */
    private String runApp(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        System.setOut(new PrintStream(buffer));
        try {
            CircusDriverApp.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return buffer.toString();
    }

    @Test
    void testDayOfWeekDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.0001);
        assertEquals(7, DayOfWeek.values().length);
    }

    @Test
    void testCustomInputMismatchException() {
        CustomInputMismatchException e = new CustomInputMismatchException("bad");
        assertEquals("bad", e.getMessage());
        assertTrue(e instanceof InputMismatchException);
    }

    @Test
    void testExitImmediately() {
        String out = runApp("11\n");
        assertTrue(out.contains("Welcome to Bob's Circus"));
        assertTrue(out.contains("Goodbye"));
        assertTrue(out.contains("Programmer: Daniel Miranda"));
    }

    @Test
    void testInvalidMenuInputIsHandled() {
        String out = runApp("abc\n99\n11\n");
        assertTrue(out.contains("Invalid input. Please enter a number."));
        assertTrue(out.contains("Invalid option"));
        assertTrue(out.contains("Goodbye"));
    }

    @Test
    void testAddAndDisplayAnimalThroughMenu() {
        String out = runApp("1\n1\nShila\n3\nRetriever\nBrown\n5\n11\n");
        assertTrue(out.contains("Animal added successfully."));
        assertTrue(out.contains("Name: Shila"));
    }

    @Test
    void testAddPersonAndBuildingThroughMenu() {
        String out = runApp("2\n1\nJohn\n35\n10\nManager\n3\n2\nRed\n10\n5\n6\n7\n11\n");
        assertTrue(out.contains("Person added successfully."));
        assertTrue(out.contains("Building added successfully."));
        assertTrue(out.contains("Job: Manager"));
        assertTrue(out.contains("Ticketing Office"));
    }

    @Test
    void testSortAndSearchThroughMenu() {
        String out = runApp("1\n1\nZed\n9\nx\ny\n1\n2\nAbe\n2\nx\ny\n9\n8\n10\nabe\n11\n");
        assertTrue(out.contains("Animals sorted by name."));
        assertTrue(out.contains("Animals sorted by age."));
        assertTrue(out.contains("Animal found"));
    }

    @Test
    void testTicketSingleGroupWeekdayAdultLower() {
        // base 20, Monday(10%), adult, lower level, 2 tickets => 20*0.9*2 = 36.00
        String out = runApp("4\n20\n1\n3\n1\n2\nn\n11\n");
        assertTrue(out.contains("Regular ticket price: $20.00"));
        assertTrue(out.contains("Final Total Amount: $36.00"));
    }

    @Test
    void testTicketMultipleGroupsAndSeatRules() {
        // Group 1: Saturday, senior (5%), T-level (x2), 5 tickets => 20*2*0.95*5 = 190.00
        // Group 2: Sunday, child (10%), upper (5%), 1 ticket => 20*0.85 = 17.00
        String out = runApp("4\n20\n6\n4\n2\n5\ny\n7\n1\n3\n1\nn\n11\n");
        assertTrue(out.contains("Final Total Amount: $207.00"));
        assertTrue(out.contains("senior"));
        assertTrue(out.contains("child"));
    }

    @Test
    void testTicketInvalidSelectionsHandled() {
        // invalid day (9), invalid customer (7), invalid seat (8), then a valid group
        String out = runApp("4\n10\n9\n6\n7\n6\n3\n8\n6\n3\n1\n1\nn\n11\n");
        assertTrue(out.contains("Invalid choice. Please select a valid day."));
        assertTrue(out.contains("Invalid customer type."));
        assertTrue(out.contains("Invalid seat location."));
        assertTrue(out.contains("Final Total Amount: $10.00"));
    }
}
