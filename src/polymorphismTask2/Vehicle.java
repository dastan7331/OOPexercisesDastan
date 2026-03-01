package polymorphismTask2;

public class Vehicle {
    protected int speed;

    public Vehicle() {
        speed = 0;
    }

    public void speedUp() {
        speed += 5;
        System.out.println("Vehicle speed: " + speed + " km/h");
    }
}