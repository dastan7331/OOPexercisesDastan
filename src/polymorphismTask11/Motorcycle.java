package polymorphismTask11;

public class Motorcycle extends Vehicle {
    public void startEngine() {
        System.out.println("Motorcycle engine starts with kick or button");
    }

    public void stopEngine() {
        System.out.println("Motorcycle engine stops using kill switch");
    }
}