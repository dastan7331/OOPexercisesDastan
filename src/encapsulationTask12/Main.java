package encapsulationTask12;

public class Main {
    public static void main(String[] args) {
        Account account = new Account();
        account.setAccountNumber("250107034");
        account.setAccountHolder("Rustamov Dastan");
        account.setBalance(1000);

        account.deposit(500);
        account.withdraw(200);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: $" + account.getBalance());
    }
}