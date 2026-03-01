package inheritanceTask10;

public class Developer extends Employee {
    private int completedTasks;

    public Developer(String name, String address, double salary, String jobTitle, int completedTasks) {
        super(name, address, salary, jobTitle);
        this.completedTasks = completedTasks;
    }

    public double calculateBonus() {
        return salary * 0.15 + completedTasks * 50;
    }

    public void manageProjects() {
        System.out.println(name + " is developing software projects.");
    }
}