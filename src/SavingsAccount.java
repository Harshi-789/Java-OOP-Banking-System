public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal Successful.");
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n===== Savings Account =====");
        super.displayDetails();
    }
}