import java.util.ArrayList;

/**
 * ------------------------------------------------------------
 * ATM Interface Project
 * Oasis Infobyte Java Development Internship
 *
 * Bank.java
 *
 * This class manages all bank accounts.
 * ------------------------------------------------------------
 */

public class Bank {

    // Store all bank accounts
    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Add a new account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Find account by Account ID
    public Account findAccount(String accountId) {

        for (Account account : accounts) {

            if (account.getAccountId().equals(accountId)) {
                return account;
            }

        }

        return null;
    }

    // Login Authentication
    public Account authenticate(String accountId, String pin) {

        Account account = findAccount(accountId);

        if (account != null && account.getPin().equals(pin)) {
            return account;
        }

        return null;
    }

}
