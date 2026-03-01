package polymorphismTask6;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0, 4.0);

        System.out.println("Circle area: " + circle.getArea() + ", perimeter: " + circle.getPerimeter());
        System.out.println("Rectangle area: " + rectangle.getArea() + ", perimeter: " + rectangle.getPerimeter());
        System.out.println("Triangle area: " + triangle.getArea() + ", perimeter: " + triangle.getPerimeter());
    }
}