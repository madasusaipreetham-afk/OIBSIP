import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ------------------------------------------------------------
 * ATM Interface Project
 * Oasis Infobyte Java Development Internship
 *
 * Transaction.java
 *
 * This class represents a single banking transaction.
 * It stores the transaction type, amount, and date/time.
 *
 * ------------------------------------------------------------
 */

public class Transaction {

    // Transaction details
    private String transactionType;
    private double amount;
    private String dateTime;

    // Constructor
    public Transaction(String transactionType, double amount) {

        this.transactionType = transactionType;
        this.amount = amount;

        // Store current date and time
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        dateTime = LocalDateTime.now().format(formatter);
    }

    // Getter Methods

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDateTime() {
        return dateTime;
    }

    // Display transaction information
    @Override
    public String toString() {

        return String.format(
                "%-20s ₹%.2f   [%s]",
                transactionType,
                amount,
                dateTime
        );

    }
}
