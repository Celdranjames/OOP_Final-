public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(int accNum, String owner, int pin, double balance, double interestRate) {
        super(accNum, owner, pin, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > getBalance()) {
            System.out.println("❌ Insufficient balance! Savings account does not allow overdraft.");
        } else {
            setBalance(getBalance() - amount);
            addHistory("Withdrew ₱" + amount + " | New Balance: ₱" + getBalance());
            System.out.println("Successfully withdrew ₱" + amount);
        }
    }

    @Override
    public void viewInfo() {
        super.viewInfo();
        System.out.println("Interest Rate: " + interestRate + "%\n");
    }
}