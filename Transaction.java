import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single financial transaction performed on an account.
 * This class is immutable and encapsulates all transaction-related data.
 */
public class Transaction {
    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double updatedBalance;

    /**
     * Constructs a new Transaction record.
     *
     * @param type           The type of transaction (e.g., "WITHDRAW", "DEPOSIT", "TRANSFER OUT", "TRANSFER IN")
     * @param amount         The transaction amount
     * @param updatedBalance The account balance immediately after the transaction
     */
    public Transaction(String type, double amount, double updatedBalance) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.updatedBalance = updatedBalance;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getUpdatedBalance() {
        return updatedBalance;
    }

    /**
     * Formats the transaction into a neat tabular row.
     *
     * @return Formatted string representation of the transaction
     */
    public String getFormattedDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("| %-19s | %-15s | \u20b9%,12.2f | \u20b9%,15.2f |",
                timestamp.format(formatter),
                type,
                amount,
                updatedBalance
        );
    }
}
