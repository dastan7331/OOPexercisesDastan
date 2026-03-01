package polymorphismTask11;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.startEngine();
        vehicle.stopEngine();

        Car car = new Car();
        car.startEngine();
        car.stopEngine();

        Motorcycle moto = new Motorcycle();
        moto.startEngine();
        moto.stopEngine();
    }
}