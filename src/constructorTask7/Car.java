package constructorTask7;

public class Car {
    private String make;
    private String model;
    private int year;

    public Car(String make, String model, Integer year) {
        this.make = (make == null || make.isEmpty()) ? "Unknown" : make;
        this.model = (model == null || model.isEmpty()) ? "Unknown" : model;
        this.year = (year == null) ? 0 : year;
    }

    public void printInfo() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}