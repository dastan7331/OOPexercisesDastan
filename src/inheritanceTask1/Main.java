package inheritanceTask1;

public class Main {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal();
        genericAnimal.makeSound();

        Cat cat = new Cat();
        cat.makeSound();
    }
}