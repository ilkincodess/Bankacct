public class BankAccount {
    private String accountNumber;
    private String owner;
    private double balance;

    public BankAccount(String accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance!");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }

        balance -= amount;
        System.out.println("Withdrawn: $" + amount);
        return true;
    }

    public void display() {
        System.out.println("Owner: " + owner +
                " | Acc#: " + accountNumber +
                " | Balance: $" + balance);
    }
}