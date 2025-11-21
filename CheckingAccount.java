public class CheckingAccount extends Account {
    private double overdraftLimit = -500;

    public CheckingAccount(int accNum, String owner, int pin, double balance) {
        super(accNum, owner, pin, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < overdraftLimit) {
            System.out.println("❌ Overdraft limit reached!");
        } else {
            setBalance(getBalance() - amount);
            addHistory("Withdraw ₱" + amount + " | New Balance: ₱" + getBalance());
            System.out.println("Successfully withdrew ₱" + amount);
        }
    }
}