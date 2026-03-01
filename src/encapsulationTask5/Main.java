package encapsulationTask5;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.setRadius(6.0);

        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
    }
}