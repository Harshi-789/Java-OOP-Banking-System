public class Bank {

    private BankAccount[] accounts = new BankAccount[10];
    private int count = 0;

    public void addAccount(BankAccount account) {

        if (count < accounts.length) {
            accounts[count++] = account;
            System.out.println("Account Created Successfully.");
        } else {
            System.out.println("Bank Storage Full.");
        }
    }

    public BankAccount searchAccount(int accountNumber) {

        for (int i = 0; i < count; i++) {

            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }

        return null;
    }
}