package inheritanceTask9;

public class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String fuelType;

    public Vehicle(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    public double calculateFuelEfficiency() {
        return 0;
    }

    public double calculateDistance(double hours, double speed) {
        return hours * speed;
    }

    public double getMaxSpeed() {
        return 0;
    }
}