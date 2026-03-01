package polymorphismTask4;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager("Dastan", 8000, 2000);
        Programmer programmer = new Programmer("Talant", 5000, 50, 20);

        System.out.println("Manager Salary: $" + manager.calculateSalary());
        System.out.println("Programmer Salary: $" + programmer.calculateSalary());
    }
}