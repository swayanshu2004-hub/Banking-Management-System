public class Bank {

    private BankAccount account;

    public Bank(BankAccount account) {
        this.account = account;
    }

    public void depositMoney(double amount) {
        account.deposit(amount);
    }

    public void withdrawMoney(double amount) {
        account.withdraw(amount);
    }

    public void showBalance() {
        account.checkBalance();
    }
}