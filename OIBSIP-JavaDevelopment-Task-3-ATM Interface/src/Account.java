import java.util.ArrayList;

/**
 * ------------------------------------------------------------
 * ATM Interface Project
 * Oasis Infobyte Java Development Internship
 *
 * Account.java
 *
 * This class stores account details and provides methods for
 * deposit, withdrawal and transaction history.
 *
 * ------------------------------------------------------------
 */

public class Account {

    // Account Details
    private String accountId;
    private String pin;
    private String accountHolderName;
    private double balance;

    // Stores all transactions
    private ArrayList<Transaction> transactionHistory;

    // Constructor
    public Account(String accountId, String pin, String accountHolderName, double balance) {

        this.accountId = accountId;
        this.pin = pin;
        this.accountHolderName = accountHolderName;
        this.balance = balance;

        transactionHistory = new ArrayList<>();
    }

    // Getter Methods

    public String getAccountId() {
        return accountId;
    }

    public String getPin() {
        return pin;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Money
    public void deposit(double amount) {

        balance += amount;

        transactionHistory.add(
                new Transaction("Deposit", amount)
        );
    }

    // Withdraw Money
    public boolean withdraw(double amount) {

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        transactionHistory.add(
                new Transaction("Withdraw", amount)
        );

        return true;
    }

    // Transfer Money
    public boolean transfer(Account receiver, double amount) {

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        receiver.balance += amount;

        transactionHistory.add(
                new Transaction("Transfer to " + receiver.getAccountId(), amount)
        );

        receiver.transactionHistory.add(
                new Transaction("Received from " + accountId, amount)
        );

        return true;
    }

    // Display Transaction History
    public void showTransactionHistory() {

        if (transactionHistory.isEmpty()) {

            System.out.println("\nNo transactions found.");

            return;
        }

        System.out.println("\n========== Transaction History ==========");

        for (Transaction transaction : transactionHistory) {

            System.out.println(transaction);

        }

        System.out.println("=========================================");
    }

}
