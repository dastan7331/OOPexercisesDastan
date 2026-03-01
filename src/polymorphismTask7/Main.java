package polymorphismTask7;

public class Main {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal();
        genericAnimal.move();
        genericAnimal.makeSound();

        Bird bird = new Bird();
        bird.move();
        bird.makeSound();

        Panthera panthera = new Panthera();
        panthera.move();
        panthera.makeSound();
    }
}