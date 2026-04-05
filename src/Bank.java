import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
        System.out.println("Account created successfully!");
    }

    public BankAccount findAccount(String accNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void transfer(String from, String to, double amount) {
        BankAccount sender = findAccount(from);
        BankAccount receiver = findAccount(to);

        if (sender == null || receiver == null) {
            System.out.println("Account not found!");
            return;
        }

        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Transfer successful!");
        }
    }

    public void showAllAccounts() {
        for (BankAccount acc : accounts) {
            acc.display();
        }
    }
}