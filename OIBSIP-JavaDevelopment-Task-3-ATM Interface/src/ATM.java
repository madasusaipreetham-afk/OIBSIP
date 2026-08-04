import java.util.Scanner;

/**
 * ------------------------------------------------------------
 * ATM Interface Project
 * Oasis Infobyte Java Development Internship
 *
 * ATM.java
 *
 * Handles user login and ATM operations.
 * ------------------------------------------------------------
 */

public class ATM {

    private Bank bank;
    private Scanner scanner;

    public ATM(Bank bank) {

        this.bank = bank;
        scanner = new Scanner(System.in);

    }

    public void start() {

        System.out.println("=================================");
        System.out.println("      WELCOME TO ATM SYSTEM      ");
        System.out.println("=================================");

        int attempts = 3;
        Account currentAccount = null;

        while (attempts > 0) {

            System.out.print("\nEnter User ID : ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN : ");
            String pin = scanner.nextLine();

            currentAccount = bank.authenticate(userId, pin);

            if (currentAccount != null) {

                System.out.println("\nLogin Successful!");
                menu(currentAccount);
                return;

            } else {

                attempts--;

                System.out.println("\nInvalid User ID or PIN");

                if (attempts > 0) {

                    System.out.println("Attempts Remaining : " + attempts);

                }

            }

        }

        System.out.println("\nAccount Locked!");
    }

    private void menu(Account account) {

        while (true) {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    account.showTransactionHistory();

                    break;

                case 2:

                    System.out.print("Enter Amount : ");

                    double withdrawAmount = scanner.nextDouble();

                    if (account.withdraw(withdrawAmount)) {

                        System.out.println("Withdrawal Successful.");

                    } else {

                        System.out.println("Insufficient Balance.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Amount : ");

                    double depositAmount = scanner.nextDouble();

                    account.deposit(depositAmount);

                    System.out.println("Deposit Successful.");

                    break;

                case 4:

                    scanner.nextLine();

                    System.out.print("Enter Receiver Account ID : ");

                    String receiverId = scanner.nextLine();

                    Account receiver = bank.findAccount(receiverId);

                    if (receiver == null) {

                        System.out.println("Account Not Found.");

                        break;

                    }

                    System.out.print("Enter Amount : ");

                    double transferAmount = scanner.nextDouble();

                    if (account.transfer(receiver, transferAmount)) {

                        System.out.println("Transfer Successful.");

                    } else {

                        System.out.println("Insufficient Balance.");

                    }

                    break;

                case 5:

                    System.out.printf("Current Balance : ₹%.2f%n",
                            account.getBalance());

                    break;

                case 6:

                    System.out.println("\nThank You For Using Our ATM.");

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

}