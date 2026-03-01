package inheritanceTask5;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500);
        account.withdraw(200);
        System.out.println("BankAccount Balance: $" + account.getBalance());

        SavingsAccount savings = new SavingsAccount(500);
        savings.withdraw(450);
        System.out.println("SavingsAccount Balance: $" + savings.getBalance());
        savings.withdraw(50);
        System.out.println("SavingsAccount Balance: $" + savings.getBalance());
    }
}