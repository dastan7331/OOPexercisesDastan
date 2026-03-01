package homeworkTask2;

public class Main {
    public static void main(String[] args) {
        Person person = new Person();
        person.setName("Dastan");
        person.setAge(18);
        System.out.println("Person Name: " + person.getName() + ", Age: " + person.getAge());

        Employee emp = new Employee();
        emp.setEmployeeName("Talant");
        emp.setEmployeeId(101);
        System.out.println("Employee Name: " + emp.getEmployeeName() + ", ID: " + emp.getEmployeeId());
    }
}