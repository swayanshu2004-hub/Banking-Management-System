import java.util.ArrayList;

public class BankAccount {

    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private ArrayList<Transaction> transactions;

    // Constructor
    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        transactions = new ArrayList<>();
    }

    // Deposit Money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(
            new Transaction("DEPOSIT", amount, balance)
        );
            System.out.println("Deposit Successful.");
            System.out.println("Deposited Amount: " + amount);
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            transactions.add(
            new Transaction("WITHDRAWAL", amount, balance)
        );
            System.out.println("Withdrawal Successful.");
            System.out.println("Withdrawn Amount: " + amount);
            System.out.println("Current Balance: " + balance);
        }
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
    return accountNumber;
    }

        public void displayAccountDetails() {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        }

        public void displayTransactionHistory() {

    if (transactions.isEmpty()) {
        System.out.println("No Transactions Available!");
        return;
    }

    System.out.println("\n===== TRANSACTION HISTORY =====");

    for (Transaction transaction : transactions) {
        transaction.displayTransaction();
    }
}
}