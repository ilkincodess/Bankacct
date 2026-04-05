import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    String accNum = scanner.nextLine();

                    System.out.print("Enter owner name: ");
                    String name = scanner.nextLine();

                    bank.createAccount(accNum, name);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();

                    BankAccount acc = bank.findAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();
                        acc.deposit(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();

                    acc = bank.findAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();
                        acc.withdraw(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("From account: ");
                    String from = scanner.nextLine();

                    System.out.print("To account: ");
                    String to = scanner.nextLine();

                    System.out.print("Amount: ");
                    double amount = scanner.nextDouble();

                    bank.transfer(from, to, amount);
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();

                    acc = bank.findAccount(accNum);
                    if (acc != null) {
                        System.out.println("Balance: $" + acc.getBalance());
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}