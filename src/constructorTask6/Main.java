package constructorTask6;

public class Main {
    public static void main(String[] args) {
        Account account1 = new Account("123", 1000);
        Account account2 = new Account("", -5555);

        account1.printInfo();
        account2.printInfo();
    }
}