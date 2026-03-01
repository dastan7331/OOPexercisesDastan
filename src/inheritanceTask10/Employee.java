package inheritanceTask10;

public class Employee {
    protected String name;
    protected String address;
    protected double salary;
    protected String jobTitle;

    public Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    public String generatePerformanceReport() {
        return "Performance report for " + name;
    }

    public void manageProjects() {
    }
}