public class Transaction {

    private String type;
    private double amount;
    private double balanceAfterTransaction;

    public Transaction(String type, double amount, double balanceAfterTransaction) {
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
    }

    public void displayTransaction() {
        System.out.println(
                type + " | Amount: " + amount
                + " | Balance: " + balanceAfterTransaction
        );
    }
}