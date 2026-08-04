import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles the ATM User Interface and interaction logic.
 */
public class ATM {
    private final Bank bank;
    private Account currentAccount;
    private final Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the ATM session, starting with authentication.
     */
    public void start() {
        printHeader("WELCOME TO ATM INTERFACE");
        
        if (!runLogin()) {
            System.out.println("\n==============================================");
            System.out.println(" Account Blocked. Too many incorrect attempts.");
            System.out.println("==============================================");
            return;
        }

        System.out.println("\nWelcome to ATM Interface");
        runMainMenu();
    }

    /**
     * Executes the login system allowing up to 3 incorrect PIN attempts.
     */
    private boolean runLogin() {
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine().trim();
            System.out.print("Enter PIN:     ");
            String pin = scanner.nextLine().trim();

            if (userId.isEmpty() || pin.isEmpty()) {
                System.out.println("Error: User ID and PIN cannot be empty. Please try again.\n");
                continue;
            }

            Account account = bank.authenticate(userId, pin);
            if (account != null) {
                currentAccount = account;
                return true;
            }

            attempts++;
            int remaining = MAX_ATTEMPTS - attempts;
            System.out.println("Wrong User ID or PIN.");
            if (remaining > 0) {
                System.out.println("Attempts remaining: " + remaining + "\n");
            }
        }
        return false;
    }

    /**
     * Loops the main menu options.
     */
    private void runMainMenu() {
        boolean quit = false;
        while (!quit) {
            printMenu();
            int choice = promptForInt("Choose an option (1-6): ");
            
            switch (choice) {
                case 1:
                    handleTransactionHistory();
                    break;
                case 2:
                    handleWithdraw();
                    break;
                case 3:
                    handleDeposit();
                    break;
                case 4:
                    handleTransfer();
                    break;
                case 5:
                    handleCheckBalance();
                    break;
                case 6:
                    System.out.println("\nThank you for using ATM Interface.");
                    quit = true;
                    break;
                default:
                    System.out.println("Invalid menu choice. Please select option 1 to 6.");
            }
        }
    }

    /**
     * Prints the main menu header and options.
     */
    private void printMenu() {
        System.out.println("\n----------------------------------------------");
        System.out.println("                  MAIN MENU                   ");
        System.out.println("----------------------------------------------");
        System.out.println("1. Transaction History");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Check Balance");
        System.out.println("6. Quit");
        System.out.println("----------------------------------------------");
    }

    /**
     * Displays all transaction details in a neat tabular layout.
     */
    private void handleTransactionHistory() {
        printHeader("TRANSACTION HISTORY");
        ArrayList<Transaction> history = currentAccount.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions found for this account.");
            return;
        }

        System.out.println("+---------------------+-----------------+--------------+-----------------+");
        System.out.println("| Date & Time         | Type            | Amount       | Updated Balance |");
        System.out.println("+---------------------+-----------------+--------------+-----------------+");
        for (Transaction tx : history) {
            System.out.println(tx.getFormattedDetails());
        }
        System.out.println("+---------------------+-----------------+--------------+-----------------+");
    }

    /**
     * Prompts for and executes a withdrawal.
     */
    private void handleWithdraw() {
        printHeader("WITHDRAW");
        double amount = promptForDouble("Enter withdrawal amount (\u20b9): ");
        if (amount <= 0) {
            System.out.println("Error: Amount must be greater than zero.");
            return;
        }

        boolean success = currentAccount.withdraw(amount);
        if (!success) {
            System.out.println("Insufficient Funds.");
        } else {
            System.out.printf("Successfully withdrew \u20b9%,.2f.%n", amount);
            System.out.printf("Updated Balance: \u20b9%,.2f%n", currentAccount.getBalance());
        }
    }

    /**
     * Prompts for and executes a deposit.
     */
    private void handleDeposit() {
        printHeader("DEPOSIT");
        double amount = promptForDouble("Enter deposit amount (\u20b9): ");
        if (amount <= 0) {
            System.out.println("Error: Amount must be greater than zero.");
            return;
        }

        currentAccount.deposit(amount);
        System.out.printf("Successfully deposited \u20b9%,.2f.%n", amount);
        System.out.printf("Updated Balance: \u20b9%,.2f%n", currentAccount.getBalance());
    }

    /**
     * Prompts for recipient and amount, then executes transfer.
     */
    private void handleTransfer() {
        printHeader("TRANSFER");
        System.out.print("Enter Receiver Account Number: ");
        String receiverAccNum = scanner.nextLine().trim();

        if (receiverAccNum.isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
            return;
        }

        if (receiverAccNum.equals(currentAccount.getAccountNumber())) {
            System.out.println("Error: You cannot transfer to your own account.");
            return;
        }

        // Validate receiver account is numeric
        if (!receiverAccNum.matches("\\d+")) {
            System.out.println("Error: Receiver Account Number must contain digits only.");
            return;
        }

        double amount = promptForDouble("Enter transfer amount (\u20b9): ");
        if (amount <= 0) {
            System.out.println("Error: Amount must be greater than zero.");
            return;
        }

        // Look up target account, or dynamically register/create it if it doesn't exist
        Account receiver = bank.findAccountByNumber(receiverAccNum);
        if (receiver == null) {
            // Dynamically simulate / create receiver account to allow any valid account number transfer
            receiver = new Account("user_" + receiverAccNum, "0000", receiverAccNum, 0.0);
            bank.addAccount(receiver);
        }

        boolean success = currentAccount.transfer(receiver, amount);
        if (!success) {
            System.out.println("Insufficient Funds.");
        } else {
            System.out.printf("Successfully transferred \u20b9%,.2f to Account %s.%n", amount, receiverAccNum);
            System.out.printf("Updated Balance: \u20b9%,.2f%n", currentAccount.getBalance());
        }
    }

    /**
     * Displays current account balance.
     */
    private void handleCheckBalance() {
        printHeader("CHECK BALANCE");
        System.out.printf("Current Account Balance: \u20b9%,.2f%n", currentAccount.getBalance());
    }

    /**
     * Utility method to print clean headers.
     */
    private void printHeader(String title) {
        System.out.println("\n==============================================");
        System.out.printf("  %s%n", title);
        System.out.println("==============================================");
    }

    /**
     * Safely reads an integer with validation.
     */
    private int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Non-numeric input. Please enter a valid number.");
            }
        }
    }

    /**
     * Safely reads a double with validation.
     */
    private double promptForDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Non-numeric input. Please enter a valid amount.");
            }
        }
    }
}
