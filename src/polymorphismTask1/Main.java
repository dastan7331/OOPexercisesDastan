package polymorphismTask1;

public class Main {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal();
        genericAnimal.Sound();

        Bird bird = new Bird();
        bird.Sound();

        Cat cat = new Cat();
        cat.Sound();
    }
}