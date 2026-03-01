package inheritanceTask8;

public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println("Shape Perimeter: " + shape.getPerimeter());
        System.out.println("Shape Area: " + shape.getArea());

        Circle circle = new Circle(5.0);
        System.out.println("Circle Perimeter: " + circle.getPerimeter());
        System.out.println("Circle Area: " + circle.getArea());
    }
}