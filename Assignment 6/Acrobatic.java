/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: Acrobatic is a Person subclass that stores the job of a circus employee.
 * Due: 12/7/2026
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Daniel Miranda
 */

/**
 * Represents a circus Acrobatic employee. Extends {@link Person} and adds a job title.
 */
public class Acrobatic extends Person {
    private String job;

    /**
     * Creates a Acrobatic.
     * @param name the employee name
     * @param age the employee age
     * @param yearsWorked years the employee has worked at the circus
     * @param job the job title
     */
    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    /**
     * @return the job title
     */
    public String getJob() {
        return job;
    }

    @Override
    public String toString() {
        // Explicit \n (not %n) so the text is identical on every platform
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }
}
