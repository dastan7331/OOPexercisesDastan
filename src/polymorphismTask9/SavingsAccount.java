package polymorphismTask9;

public class SavingsAccount extends BankAccount {
    private double minBalance = 100;

    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minBalance) {
            balance -= amount;
        } else {
            System.out.println("Cannot withdraw: minimum balance of " + minBalance + " required.");
        }
    }
}