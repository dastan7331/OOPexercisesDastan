package inheritanceTask9;

public class Motorcycle extends Vehicle {
    private boolean sportModel;

    public Motorcycle(String make, String model, int year, String fuelType, boolean sportModel) {
        super(make, model, year, fuelType);
        this.sportModel = sportModel;
    }

    public double calculateFuelEfficiency() {
        return sportModel ? 20 : 25;
    }

    public double getMaxSpeed() {
        return sportModel ? 200 : 160;
    }
}