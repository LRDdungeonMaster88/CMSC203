/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: CustomInputMismatchException reports invalid (non-numeric) menu input.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */
import java.util.InputMismatchException;

// Custom exception class for input mismatches
public class CustomInputMismatchException extends InputMismatchException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message.
     * @param message description of the problem
     */
    public CustomInputMismatchException(String message) {
        super(message);
    }
}
