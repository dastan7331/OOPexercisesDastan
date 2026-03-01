package inheritanceTask9;

public class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String make, String model, int year, String fuelType, double loadCapacity) {
        super(make, model, year, fuelType);
        this.loadCapacity = loadCapacity;
    }

    public double calculateFuelEfficiency() {
        return 5 - (loadCapacity / 1000);
    }

    public double getMaxSpeed() {
        return 120;
    }
}