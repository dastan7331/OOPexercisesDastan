package polymorphismTask4;

public class Programmer extends Employee {
    private double baseSalary;
    private int hoursWorked;
    private double hourlyRate;

    public Programmer(String name, double baseSalary, int hoursWorked, double hourlyRate) {
        super(name);
        this.baseSalary = baseSalary;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculateSalary() {
        return baseSalary + (hoursWorked * hourlyRate);
    }
}