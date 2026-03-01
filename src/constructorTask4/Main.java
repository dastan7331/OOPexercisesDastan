package constructorTask4;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student(99, "Dastan", "A");

        student1.printInfo();
        student2.printInfo();
    }
}