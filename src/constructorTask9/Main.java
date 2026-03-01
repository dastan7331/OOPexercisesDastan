package constructorTask9;

public class Main {
    public static void main(String[] args) {
        String[] students = {"Dastan", "Uluk", "Talant"};
        Classroom classroom = new Classroom("Grade 11", students);
        classroom.printInfo();
    }
}