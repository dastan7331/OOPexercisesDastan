package inheritanceTask9;

public class Main {
    public static void main(String[] args) {
        Truck truck = new Truck("Volvo", "FH16", 2020, "Diesel", 5000);
        Car car = new Car("Toyota", "Camry", 2014, "Rosneft'", 5);
        Motorcycle moto = new Motorcycle("Yamaha", "R1", 2021, "Petrol", true);

        System.out.println("Truck fuel efficiency: " + truck.calculateFuelEfficiency() + " km/l");
        System.out.println("Truck max speed: " + truck.getMaxSpeed() + " km/h");

        System.out.println("Car fuel efficiency: " + car.calculateFuelEfficiency() + " km/l");
        System.out.println("Car max speed: " + car.getMaxSpeed() + " km/h");

        System.out.println("Motorcycle fuel efficiency: " + moto.calculateFuelEfficiency() + " km/l");
        System.out.println("Motorcycle max speed: " + moto.getMaxSpeed() + " km/h");

        System.out.println("Car distance in 2 hours at 100 km/h: " + car.calculateDistance(2, 100) + " km");
    }
}