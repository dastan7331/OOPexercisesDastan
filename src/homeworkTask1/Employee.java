package homeworkTask1;

public class Employee {
    private String employeeName;
    private int employeeId;

    public Employee() {
        this.employeeName = "No Name";
        this.employeeId = 0;
    }

    public Employee(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    public void display() {
        System.out.println("Employee Name: " + employeeName + ", ID: " + employeeId);
    }
}