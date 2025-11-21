import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();
    static int nextAccNum = 1;

    public static void main(String[] args) {

        int option;

        do {
            System.out.println("\n BANK SYSTEM MENU");
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Withdraw");
            System.out.println("4. Deposit");
            System.out.println("5. View Account Information");
            System.out.println("6. View Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1 -> createAccount();
                case 2 -> checkBalance();
                case 3 -> withdrawMoney();
                case 4 -> depositMoney();
                case 5 -> viewInfo();
                case 6 -> viewHistory();
                case 7 -> System.out.println("Thank you for using Bank System!");
                default -> System.out.println("Invalid option!");
            }

        } while (option != 7);
    }

    // ------- CREATE ACCOUNT -------
    public static void createAccount() {
        sc.nextLine();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Create a 3-digit PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter initial deposit: ");
        double deposit = sc.nextDouble();

        System.out.println("\n1. Savings Account");
        System.out.println("2. Checking Account");
        System.out.print("Choose account type: ");
        int type = sc.nextInt();

        Account acc;

        if (type == 1) {
            System.out.print("Enter interest rate: ");
            double rate = sc.nextDouble();
            acc = new SavingsAccount(nextAccNum, name, pin, deposit, rate);
        } else {
            acc = new CheckingAccount(nextAccNum, name, pin, deposit);
        }

        accounts.add(acc);

        System.out.println("\nACCOUNT SUCCESSFULLY CREATED!");
        acc.viewInfo();

        nextAccNum++;
    }

    // ------- LOGIN FUNCTION -------
    public static Account login() {
        sc.nextLine();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your PIN: ");
        int pin = sc.nextInt();

        for (Account acc : accounts) {
            if (acc.getOwnerName().equals(name) && acc.getPin() == pin) {
                return acc;
            }
        }

        System.out.println("❌ Account not found!");
        return null;
    }

    // ------- BALANCE CHECK -------
    public static void checkBalance() {
        Account acc = login();
        if (acc != null) {
            System.out.println("Current Balance: ₱" + acc.getBalance());
        }
    }

    // ------- WITHDRAW -------
    public static void withdrawMoney() {
        Account acc = login();
        if (acc != null) {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            acc.withdraw(amount);
        }
    }

    // ------- DEPOSIT -------
    public static void depositMoney() {
        Account acc = login();
        if (acc != null) {
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            acc.deposit(amount);
            System.out.println("Deposit successful!");
        }
    }

    // ------- VIEW INFO -------
    public static void viewInfo() {
        Account acc = login();
        if (acc != null) {
            acc.viewInfo();
        }
    }

    // ------- VIEW HISTORY -------
    public static void viewHistory() {
        Account acc = login();
        if (acc != null) {
            acc.viewHistory();
        }
    }
}