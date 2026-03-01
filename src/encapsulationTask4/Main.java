package encapsulationTask4;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setEmployeeId(250107034);
        emp.setEmployeeName("Dastan");
        emp.setEmployeeSalary(5500.75);

        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.println("Employee Salary: " + emp.getEmployeeSalary());
    }
}