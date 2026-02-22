import java.util.ArrayList;

public class Account {
    private int accountNumber;
    private String name;
    private int pin;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, String name, int pin) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean verifyPin(int pin) {
        return this.pin == pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println(" Amount deposited successfully");
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            System.out.println(" Amount withdrawn successfully");
        }
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("---- Transaction History ----");
        for (Transaction t : transactions) {
            System.out.println(
                t.getType() + " | ₹" + t.getAmount() + " | " + t.getDate()
            );
        }
    }
}