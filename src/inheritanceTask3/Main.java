package inheritanceTask3;

public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println("Shape area: " + shape.getArea());

        Rectangle rectangle = new Rectangle(5.0, 3.0);
        System.out.println("Rectangle area: " + rectangle.getArea());
    }
}