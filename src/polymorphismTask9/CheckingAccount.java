package polymorphismTask9;

public class CheckingAccount extends BankAccount {
    private double transactionFee = 2.0;

    public CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    public void withdraw(double amount) {
        if (amount + transactionFee <= balance) {
            balance -= (amount + transactionFee);
        } else {
            System.out.println("Cannot withdraw: insufficient funds including transaction fee.");
        }
    }
}