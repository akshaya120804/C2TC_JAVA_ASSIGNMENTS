package Assignment6;

import java.util.Scanner;

public class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take account details from user
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        BankAccount account = new BankAccount(accNo, initialBalance);

        // Menu-driven program
        int choice;
        do {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double depAmount = sc.nextDouble();
                        account.deposit(depAmount);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double wdAmount = sc.nextDouble();
                        account.withdraw(wdAmount);
                        break;

                    case 3:
                        account.displayBalance();
                        break;

                    case 4:
                        System.out.println("Exiting... Thank you for banking!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (InvalidAmountException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Operation completed.");
            }
        } while (choice != 4);

        sc.close();
    }
}