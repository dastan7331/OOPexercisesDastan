package polymorphismTask8;

public class Square extends Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    public void draw() {
        System.out.println("Drawing a square");
    }

    public double calculateArea() {
        return side * side;
    }
}