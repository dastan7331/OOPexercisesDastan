package encapsulationTask1;

public class Main {
    public static void main(String[] args) {
        Person person = new Person();
        person.setName("Dastan");
        person.setAge(18);
        person.setCountry("USA");

        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());
    }
}