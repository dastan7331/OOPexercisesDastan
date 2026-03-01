package polymorphismTask6;

public class Triangle extends Shape {
    private double a;
    private double b;
    private double c;
    private double height;

    public Triangle(double a, double b, double c, double height) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.height = height;
    }

    public double getArea() {
        return 0.5 * a * height;
    }

    public double getPerimeter() {
        return a + b + c;
    }
}