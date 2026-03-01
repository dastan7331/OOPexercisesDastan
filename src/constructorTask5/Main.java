package constructorTask5;

public class Main {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(10.5, 5.0);
        Rectangle rect2 = new Rectangle(rect1);

        rect1.printInfo();
        rect2.printInfo();
    }
}