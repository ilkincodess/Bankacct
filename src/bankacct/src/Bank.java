import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void createAccount(String accountNumber, String ownerName) {
        BankAccount newAccount = new BankAccount(accountNumber, ownerName);
        accounts.add(newAccount);
        System.out.println("Account created successfully!");
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void transfer(String fromAcc, String toAcc, double amount) {
        BankAccount sender = findAccount(fromAcc);
        BankAccount receiver = findAccount(toAcc);

        if (sender == null || receiver == null) {
            System.out.println("One or both accounts not found.");
            return;
        }

        if (sender.getBalance() >= amount) {
            sender.withdraw(amount);
            receiver.deposit(amount);
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}