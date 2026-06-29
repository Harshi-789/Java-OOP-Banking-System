public class CurrentAccount extends BankAccount {

    private double overdraftLimit = 5000;

    public CurrentAccount(int accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= getBalance() + overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal Successful.");
        } else {
            System.out.println("Overdraft Limit Exceeded.");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("\n===== Current Account =====");
        super.displayDetails();
        System.out.println("Overdraft Limit : ₹" + overdraftLimit);
    }
}