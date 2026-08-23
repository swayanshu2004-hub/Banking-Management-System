import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        boolean exit = false;

        while (!exit) {

            try {
                System.out.println("\n===== Banking Management System =====");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. Account Details");
                System.out.println("6. Display All Accounts");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();
                        sc.nextLine();

                        if (accountNumber <= 0) {
                            System.out.println("Account Number Must Be Greater Than 0!");
                            break;
                        }

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        if (name.trim().isEmpty()) {
                        System.out.println("Account Holder Name Cannot Be Empty!");
                        break;
                    }

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println(
                                    "Initial Balance Cannot Be Negative!"
                            );
                            break;
                        }

                        BankAccount account =
                                new BankAccount(
                                        accountNumber,
                                        name,
                                        balance
                                );

                        bank.addAccount(account);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        int depositAccountNumber = sc.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();

                        bank.depositMoney(
                                depositAccountNumber,
                                depositAmount
                        );
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        int withdrawAccountNumber = sc.nextInt();

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        bank.withdrawMoney(
                                withdrawAccountNumber,
                                withdrawAmount
                        );
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        int balanceAccountNumber = sc.nextInt();

                        bank.showBalance(balanceAccountNumber);
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        int detailsAccountNumber = sc.nextInt();

                        bank.showAccountDetails(detailsAccountNumber);
                        break;

                    case 6:
                        System.out.print("Enter Account Number: ");
                        int transactionAccountNumber = sc.nextInt();

                        bank.showTransactionHistory(transactionAccountNumber);
                        break;

                    case 7:
                        bank.displayAllAccounts();
                        break;

                    case 8:
                        exit = true;
                        System.out.println(
                                "Thank You For Using Banking Management System."
                        );
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                        "Invalid Input! Please Enter Numbers Only."
                );

                sc.nextLine();
            }
        }

        sc.close();
    }
}