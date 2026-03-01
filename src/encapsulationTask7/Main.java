package encapsulationTask7;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.setStudentId(250107034);
        student.setStudentName("Dastan");
        student.addGrade(95.6);
        student.addGrade(101);

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());
        System.out.println("Grades: " + student.getGrades());
    }
}