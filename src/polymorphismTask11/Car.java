package polymorphismTask11;

public class Car extends Vehicle {
    public void startEngine() {
        System.out.println("Car engine starts with ignition key");
    }

    public void stopEngine() {
        System.out.println("Car engine stops with ignition key");
    }
}