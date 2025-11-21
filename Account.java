import java.util.ArrayList;

public abstract class Account {
    private int accountNumber;
    private String ownerName;
    private int pin;
    private double balance;
    private ArrayList<String> history = new ArrayList<>();

    public Account(int accNum, String owner, int pin, double balance) {
        this.accountNumber = accNum;
        this.ownerName = owner;
        this.pin = pin;
        this.balance = balance;

        addHistory("Account created with initial deposit ₱" + balance);
    }

    public int getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public int getPin() { return pin; }
    public double getBalance() { return balance; }

    protected void setBalance(double amount) { this.balance = amount; }

    public void deposit(double amount) {
        balance += amount;
        addHistory("Deposited ₱" + amount + " | New Balance: ₱" + balance);
    }

    public abstract void withdraw(double amount);

    public void addHistory(String record) {
        history.add(record);
    }

    public void viewHistory() {
        System.out.println("\n===== TRANSACTION HISTORY =====");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String h : history) {
                System.out.println("- " + h);
            }
        }
        System.out.println("================================\n");
    }

    public void viewInfo() {
        System.out.println("\n===== ACCOUNT INFORMATION =====");
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₱" + balance);
        System.out.println("================================\n");
    }
}