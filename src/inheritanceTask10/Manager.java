package inheritanceTask10;

public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, String address, double salary, String jobTitle, int teamSize) {
        super(name, address, salary, jobTitle);
        this.teamSize = teamSize;
    }

    public double calculateBonus() {
        return salary * 0.2 + teamSize * 100;
    }

    public void manageProjects() {
        System.out.println(name + " is managing " + teamSize + " team members.");
    }
}