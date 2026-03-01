package constructorTask2;

public class Dog {
    private String name;
    private String color;

    public Dog(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Color: " + color);
    }
}