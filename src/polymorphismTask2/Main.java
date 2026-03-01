package polymorphismTask2;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.speedUp();

        Car car = new Car();
        car.speedUp();

        Bicycle bicycle = new Bicycle();
        bicycle.speedUp();
    }
}