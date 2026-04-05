import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show All Accounts");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    System.out.print("Enter owner name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();
                    sc.nextLine(); // FIX: clear buffer

                    bank.addAccount(new BankAccount(accNum, owner, balance));
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accNum = sc.nextLine();

                    BankAccount acc = bank.findAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine(); // FIX
                        acc.deposit(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNum = sc.nextLine();

                    acc = bank.findAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine(); // FIX
                        acc.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("From account: ");
                    String from = sc.nextLine();

                    System.out.print("To account: ");
                    String to = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine(); // FIX

                    bank.transfer(from, to, amount);
                    break;

                case 5:
                    bank.showAllAccounts();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}