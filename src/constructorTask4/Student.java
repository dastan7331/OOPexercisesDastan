package constructorTask4;

public class Student {
    private int studentId;
    private String studentName;
    private String grade;

    public Student() {
        this(0, "Unknown", "Not Assigned");
    }

    public Student(int studentId, String studentName, String grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }

    public void printInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Grade: " + grade);
    }
}