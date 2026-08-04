/**
 * ------------------------------------------------------------
 * ATM Interface Project
 * Oasis Infobyte Java Development Internship
 *
 * Main.java
 *
 * This is the entry point of the ATM Interface application.
 * It creates the Bank and ATM objects and starts the program.
 *
 * Author : Your Name
 * ------------------------------------------------------------
 */

public class Main {

    public static void main(String[] args) {

        // Create the bank object
        Bank bank = new Bank();

        // Add some sample accounts
        bank.addAccount(new Account("1001", "1234", "Sai Preetham", 25000.00));
        bank.addAccount(new Account("1002", "5678", "Rahul Sharma", 18000.00));
        bank.addAccount(new Account("1003", "4321", "Priya Reddy", 35000.00));

        // Create ATM object
        ATM atm = new ATM(bank);

        // Start the ATM application
        atm.start();
    }
}