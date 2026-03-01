package inheritanceTask5;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 100) {
            balance -= amount;
        } else {
            System.out.println("Cannot withdraw. Minimum balance 100 required.");
        }
    }
}