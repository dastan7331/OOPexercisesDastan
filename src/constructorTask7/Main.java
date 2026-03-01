package constructorTask7;

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2014);
        Car car2 = new Car(null, "", null);

        car1.printInfo();
        car2.printInfo();
    }
}