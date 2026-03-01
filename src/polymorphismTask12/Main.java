package polymorphismTask12;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        Cylinder cylinder = new Cylinder(3.0, 7.0);

        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());

        cylinder.draw();
        System.out.println("Cylinder total surface area: " + cylinder.calculateArea());
    }
}