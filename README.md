# ATM Interface

A complete, professional, and robust command-line (console) ATM application built in Core Java using Object-Oriented Programming (OOP) design principles.

---

## 📁 Project Structure

```text
ATM_Interface/
│
├── Main.java          # Entry point, initializes Bank registry and launches ATM
├── ATM.java           # Controls the login loop, menu choices, and user input validation
├── Account.java       # Encapsulates account details (userId, PIN, balance, transaction logs)
├── Bank.java          # Manages collection of accounts and handles authentication
├── Transaction.java   # Models a single banking transaction with formatted details
└── README.md          # Documentation and guide
```

---

## 🛠️ Key OOP Concepts Applied

1. **Encapsulation**:
   - Fields in `Account`, `Transaction`, and `Bank` classes are marked `private` (or `final`) and exposed only through necessary public getter/setter methods.
   - For example, `Account.getTransactionHistory()` returns a copy of the list to prevent direct outside modification of the account's internal transaction log.

2. **Classes & Objects**:
   - Clean separation of concerns. `Transaction` handles transaction details, `Account` manages banking math and individual user states, `Bank` acts as the directory, and `ATM` manages the CLI session.

3. **Exception Handling & Validation**:
   - The application intercepts non-numeric inputs (e.g. text input for amounts or menu options) and handles logic errors (negative amounts, zero amounts, wrong PINs, and insufficient funds) without crashing.

4. **Collections**:
   - Uses Java standard library `ArrayList` to dynamically store transaction history and manage active bank accounts.

---

## 👤 Sample Credentials

For logging in and testing the application:

* **User ID**: `user123`
* **PIN**: `1234`
* **Starting Balance**: ₹10,000.00
* **Account Number**: `123456`

An additional target account exists for testing transfers:
* **Target Account Number**: `987654`

*(Note: Transfers to any other valid numerical account number are also supported. The system will dynamically register the new account in the bank registry.)*

---

## 🚀 How to Run the Application

Follow these steps to compile and run the application from the console:

### 1. Compile the source files
Open your terminal inside the `ATM_Interface` folder and compile all `.java` files:
```bash
javac *.java
```

### 2. Run the application
Run the compiled `Main` class:
```bash
java Main
```

---

## 💡 Features Implemented

1. **Security Lockout System**:
   - Secure login system asking for User ID and PIN.
   - Restricts incorrect PIN entries to **3 attempts max**.
   - Automatically blocks account and exits on 3 failed attempts: `Account Blocked. Too many incorrect attempts.`

2. **Main Menu**:
   - Displays repeatedly until option `6 (Quit)` is selected.
   1. **Transaction History**: Displays a table containing Date & Time, Transaction Type, Amount, and Updated Balance.
   2. **Withdraw**: Prompts for amount, checks balance, validates amount (positive, non-zero), and deducts.
   3. **Deposit**: Prompts for amount, validates, and adds to balance.
   4. **Transfer**: Prompts for target Account Number and amount, validates sender's balance, and transfers funds.
   5. **Check Balance**: Displays current balance with the local currency symbol (`₹`).
   6. **Quit**: Displays goodbye message and exits.
