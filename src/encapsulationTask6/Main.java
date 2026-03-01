package encapsulationTask6;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.setCompanyName("Toyota");
        car.setModelName("Camry");
        car.setYear(2014);
        car.setMileage(200001);

        System.out.println("Company Name: " + car.getCompanyName());
        System.out.println("Model Name: " + car.getModelName());
        System.out.println("Year: " + car.getYear());
        System.out.println("Mileage: " + car.getMileage());
    }
}