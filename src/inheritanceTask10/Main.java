package inheritanceTask10;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager("Dastan", "123545 Street", 8000, "Manager", 5);
        Developer developer = new Developer("Dosia", "456789 Avenue", 6000, "Developer", 20);
        Programmer programmer = new Programmer("Dastanchik", "012345 Road", 5000, "Programmer", 100);

        System.out.println(manager.generatePerformanceReport());
        manager.manageProjects();
        System.out.println("Manager bonus: $" + manager.calculateBonus());

        System.out.println(developer.generatePerformanceReport());
        developer.manageProjects();
        System.out.println("Developer bonus: $" + developer.calculateBonus());

        System.out.println(programmer.generatePerformanceReport());
        programmer.manageProjects();
        System.out.println("Programmer bonus: $" + programmer.calculateBonus());
    }
}