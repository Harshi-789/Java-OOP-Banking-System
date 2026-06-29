import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        while (true) {

            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Details");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number : ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Holder Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance : ");
                    double balance = sc.nextDouble();

                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");

                    System.out.print("Choose Account Type : ");
                    int type = sc.nextInt();

                    BankAccount account;

                    if (type == 1) {
                        account = new SavingsAccount(accNo, name, balance);
                    } else {
                        account = new CurrentAccount(accNo, name, balance);
                    }

                    bank.addAccount(account);
                    break;

                case 2:

                    System.out.print("Enter Account Number : ");
                    accNo = sc.nextInt();

                    BankAccount depositAcc = bank.searchAccount(accNo);

                    if (depositAcc != null) {

                        System.out.print("Enter Amount : ");
                        double amount = sc.nextDouble();

                        depositAcc.deposit(amount);

                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number : ");
                    accNo = sc.nextInt();

                    BankAccount withdrawAcc = bank.searchAccount(accNo);

                    if (withdrawAcc != null) {

                        System.out.print("Enter Amount : ");
                        double amount = sc.nextDouble();

                        withdrawAcc.withdraw(amount);

                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account Number : ");
                    accNo = sc.nextInt();

                    BankAccount balanceAcc = bank.searchAccount(accNo);

                    if (balanceAcc != null) {
                        System.out.println("Current Balance : ₹" + balanceAcc.getBalance());
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Account Number : ");
                    accNo = sc.nextInt();

                    BankAccount displayAcc = bank.searchAccount(accNo);

                    if (displayAcc != null) {
                        displayAcc.displayDetails();
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}