package constructorTask9;

public class Classroom {
    private String className;
    private String[] students;

    public Classroom(String className, String[] students) {
        this.className = className;
        this.students = students;
    }

    public void printInfo() {
        System.out.println("Class Name: " + className);
        System.out.println("Students:");
        for (String student : students) {
            System.out.println(student);
        }
    }
}