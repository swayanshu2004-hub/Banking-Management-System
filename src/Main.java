import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== Banking Management System =====");

            System.out.print("Enter Account Number: ");
            int accountNumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            BankAccount account = new BankAccount(accountNumber, name, balance);
            Bank bank = new Bank(account);

            boolean exit = false;

            while (!exit) {

                System.out.println("\n========== MENU ==========");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();
                        bank.depositMoney(depositAmount);
                        break;

                    case 2:
                        System.out.print("Enter Withdrawal Amount: ");
                        double withdrawAmount = sc.nextDouble();
                        bank.withdrawMoney(withdrawAmount);
                        break;

                    case 3:
                        bank.showBalance();
                        break;

                    case 4:
                        exit = true;
                        System.out.println("Thank You For Using Banking Management System.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid Input! Please Enter Correct Data.");
        }

        sc.close();
    }
}