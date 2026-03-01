package polymorphismTask5;

public class Main {
    public static void main(String[] args) {
        Sports sport = new Sports();
        sport.play();

        Football football = new Football();
        football.play();

        Basketball basketball = new Basketball();
        basketball.play();

        Rugby rugby = new Rugby();
        rugby.play();
    }
}