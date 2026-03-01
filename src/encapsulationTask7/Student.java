package encapsulationTask7;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private int student_id;
    private String student_name;
    private List<Double> grades = new ArrayList<>();

    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        } else {
            System.out.println("Error: Grade must be between 0 and 100");
        }
    }

    public List<Double> getGrades() {
        return new ArrayList<>(grades);
    }
}