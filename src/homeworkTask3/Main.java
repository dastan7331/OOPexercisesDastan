package homeworkTask3;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal("Some Animal");
        animal.eat();

        Dog dog = new Dog("Uluk", "Chihuahua");
        dog.eat();
        dog.bark();
    }
}