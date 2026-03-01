package polymorphismTask8;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        Square square = new Square(4.0);
        Triangle triangle = new Triangle(3.0, 6.0);

        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());

        square.draw();
        System.out.println("Square area: " + square.calculateArea());

        triangle.draw();
        System.out.println("Triangle area: " + triangle.calculateArea());
    }
}