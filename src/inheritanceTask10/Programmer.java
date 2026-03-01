package inheritanceTask10;

public class Programmer extends Employee {
    private int codingHours;

    public Programmer(String name, String address, double salary, String jobTitle, int codingHours) {
        super(name, address, salary, jobTitle);
        this.codingHours = codingHours;
    }

    public double calculateBonus() {
        return salary * 0.12 + codingHours * 10;
    }

    public void manageProjects() {
        System.out.println(name + " is programming assigned tasks.");
    }
}