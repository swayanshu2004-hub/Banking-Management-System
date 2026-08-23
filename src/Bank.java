import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {

    if (findAccount(account.getAccountNumber()) != null) {
        System.out.println("Account Number Already Exists!");
        return;
    }

    accounts.add(account);
    System.out.println("Account Created Successfully.");
}

    public BankAccount findAccount(int accountNumber) {

        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    public void depositMoney(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public void withdrawMoney(int accountNumber, double amount) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public void showBalance(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.checkBalance();
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public void showAccountDetails(int accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account != null) {
            account.displayAccountDetails();
        } else {
            System.out.println("Account Not Found!");
        }
    }


    public void displayAllAccounts() {

    if (accounts.isEmpty()) {
        System.out.println("No Accounts Available!");
        return;
    }

    System.out.println("\n===== ALL ACCOUNTS =====");

    for (BankAccount account : accounts) {
        account.displayAccountDetails();
    }
}

    public void showTransactionHistory(int accountNumber) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {
        account.displayTransactionHistory();
    } else {
        System.out.println("Account Not Found!");
    }
}
}