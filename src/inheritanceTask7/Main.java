package inheritanceTask7;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Dastan", "Nurs");
        System.out.println("Person: " + person.getFirstName() + " " + person.getLastName());

        Employee emp = new Employee("Bekzada", "Ulukbek", 101, "Manager");
        System.out.println("Employee: " + emp.getFirstName() + " " + emp.getLastName());
        System.out.println("Employee ID: " + emp.getEmployeeId());
    }
}