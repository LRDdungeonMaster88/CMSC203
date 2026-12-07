/*
 * Class: CMSC 203
 * Instructor: Grigoriy Grinberg
 * Description: TicketingOffice is a Building implementation with size, color and building type.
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
 * Represents a circus TicketingOffice building.
 */
public class TicketingOffice implements Building {
    //instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    /**
     * Creates a TicketingOffice.
     * @param color the color
     * @param length the length
     * @param width the width
     */
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getLength() {
        return length;
    }

    @Override
    public double getWidth() {
        return width;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    @Override
    public String getBuildingType() {
        return buildingType;
    }

    @Override
    public String toString() {
        return String.format("%s [Color: %s, Length: %.1f, Width: %.1f]",
                buildingType, color, length, width);
    }
}
