package homeworkTask1;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person();
        person1.display();

        Person person2 = new Person("Dastan", 18);
        person2.display();

        Employee emp1 = new Employee();
        emp1.display();

        Employee emp2 = new Employee("Ulukbek", 99);
        emp2.display();
    }
}