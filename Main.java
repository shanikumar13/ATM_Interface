/**
 * Entry point for the ATM Interface application.
 * Initializes the bank with sample data and starts the ATM interface.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize the Bank registry
        Bank bank = new Bank();

        // Create sample account requested in the requirements:
        // User ID: user123, PIN: 1234, Initial Balance: ₹10,000, Account Number: 123456
        Account primaryUser = new Account("user123", "1234", "123456", 10000.0);
        bank.addAccount(primaryUser);

        // Create an additional account in the bank database to demonstrate transfers
        Account recipientUser = new Account("recipient789", "5678", "987654", 5000.0);
        bank.addAccount(recipientUser);

        // Instantiate and run the ATM interface
        ATM atm = new ATM(bank);
        atm.start();
    }
}
