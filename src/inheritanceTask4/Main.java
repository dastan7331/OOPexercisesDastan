package inheritanceTask4;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.work();
        System.out.println("Salary: $" + emp.getSalary());

        HRManager hr = new HRManager();
        hr.work();
        hr.addEmployee();
        System.out.println("Salary: $" + hr.getSalary());
    }
}