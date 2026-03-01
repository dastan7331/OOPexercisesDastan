package polymorphismTask9;

public class Main {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(500);
        savings.withdraw(450);
        System.out.println("Savings balance: $" + savings.getBalance());

        CheckingAccount checking = new CheckingAccount(500);
        checking.withdraw(499);
        System.out.println("Checking balance: $" + checking.getBalance());
        checking.withdraw(100);
        System.out.println("Checking balance: $" + checking.getBalance());
    }
}