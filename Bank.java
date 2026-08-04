import java.util.ArrayList;

/**
 * Manages bank accounts and authentication.
 */
public class Bank {
    private final ArrayList<Account> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    /**
     * Registers a new account with the bank.
     *
     * @param account Account to add
     */
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        accounts.add(account);
    }

    /**
     * Authenticates a user by matching their User ID and PIN.
     *
     * @param userId The User ID input
     * @param pin    The PIN input
     * @return The authenticated Account object, or null if credentials are invalid
     */
    public Account authenticate(String userId, String pin) {
        Account account = findAccountById(userId);
        if (account != null && account.validatePin(pin)) {
            return account;
        }
        return null;
    }

    /**
     * Finds an account by User ID.
     *
     * @param userId User ID of the account
     * @return The Account object if found, otherwise null
     */
    public Account findAccountById(String userId) {
        for (Account account : accounts) {
            if (account.getUserId().equalsIgnoreCase(userId)) {
                return account;
            }
        }
        return null;
    }

    /**
     * Finds an account by Account Number.
     *
     * @param accountNumber Bank account number of the account
     * @return The Account object if found, otherwise null
     */
    public Account findAccountByNumber(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
}
