package homeworkTask4;

public class Main {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal();
        genericAnimal.makeSound();

        Animal cat = new Cat();
        cat.makeSound();
    }
}