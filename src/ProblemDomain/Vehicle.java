package ProblemDomain;

public abstract class Vehicle implements Rentable {

    // Common/shared fields (you can change these as your team decides)
    protected String carId;
    protected String vehicleType;
    protected String subtype;
    protected int speed;
    protected double fuel;
    protected int seats;
    protected int year;
    protected String drivetrain;
    protected double price;
    protected int available;

    protected Vehicle() {
        // TODO: your team defines constructor rules
    }

    // TODO: your team defines constructors, getters/setters as needed

    /** Persist back to vehicles.txt in the same semicolon format */
    public abstract String toFileString();

    /** Each subclass must override toString() per assignment */
    @Override
    public abstract String toString();
}
