package inheritanceTask9;

public class Car extends Vehicle {
    private int passengerCapacity;

    public Car(String make, String model, int year, String fuelType, int passengerCapacity) {
        super(make, model, year, fuelType);
        this.passengerCapacity = passengerCapacity;
    }

    public double calculateFuelEfficiency() {
        return 15 - (passengerCapacity * 0.5);
    }

    public double getMaxSpeed() {
        return 180;
    }
}