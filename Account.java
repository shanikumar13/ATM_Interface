import java.util.ArrayList;

/**
 * Represents a user's bank account with credentials, balance, and transaction history.
 */
public class Account {
    private final String userId;
    private String pin;
    private final String accountNumber;
    private double balance;
    private final ArrayList<Transaction> transactionHistory;

    /**
     * Constructs a new Account.
     *
     * @param userId        Unique user ID for login
     * @param pin           Security PIN
     * @param accountNumber Unique bank account number
     * @param initialBalance Starting balance of the account
     */
    public Account(String userId, String pin, String accountNumber, double initialBalance) {
        this.userId = userId;
        this.pin = pin;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        // Return a copy to preserve encapsulation
        return new ArrayList<>(transactionHistory);
    }

    /**
     * Validates if the provided PIN matches the account PIN.
     *
     * @param inputPin PIN entered by the user
     * @return true if valid, false otherwise
     */
    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    /**
     * Deposits money into the account and records the transaction.
     *
     * @param amount Positive double value of amount to deposit
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balance += amount;
        recordTransaction("DEPOSIT", amount);
    }

    /**
     * Withdraws money from the account and records the transaction.
     *
     * @param amount Positive double value of amount to withdraw
     * @return true if successful, false if insufficient funds
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (this.balance < amount) {
            return false;
        }
        this.balance -= amount;
        recordTransaction("WITHDRAW", amount);
        return true;
    }

    /**
     * Transfers money to a receiver account.
     *
     * @param receiver The target account for the transfer
     * @param amount   The positive double amount to transfer
     * @return true if the transfer was successful, false if balance was insufficient
     */
    public boolean transfer(Account receiver, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }
        if (this.balance < amount) {
            return false;
        }
        this.balance -= amount;
        receiver.balance += amount;
        
        recordTransaction("TRANSFER OUT", amount);
        receiver.recordTransaction("TRANSFER IN", amount);
        return true;
    }

    /**
     * Records a transaction in the history.
     */
    private void recordTransaction(String type, double amount) {
        Transaction transaction = new Transaction(type, amount, this.balance);
        transactionHistory.add(transaction);
    }
}
