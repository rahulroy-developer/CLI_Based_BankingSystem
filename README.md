# CLI Banking System 🏦

A robust, console-based banking application written in Java. This project demonstrates core Object-Oriented Programming (OOP) principles such as inheritance, abstraction, and polymorphism to manage customer accounts effectively.

## 📋 Features

* **Account Management:** Create new accounts with custom details (Name, Account Number, Initial Balance).
* **Account Types:** Supports two specific account types:
    * **Savings Account:** Earns compound interest (5% rate).
    * **Current Account:** Requires a minimum balance (1000) and imposes a penalty (200) if the balance falls below the limit.
* **Transactions:** Perform deposits and withdrawals with validation checks.
* **Interest Calculation:** specific feature for Savings Accounts to compute and deposit interest.
* **Balance Inquiry:** View current account details and balance.

## 🛠️ Tech Stack

* **Language:** Java (JDK 8 or higher)
* **Interface:** Command Line Interface (CLI)

## 📂 Project Structure

The project consists of a single source file `BankSystem.java` containing the following classes:

1.  **`Account` (Abstract Class):** Defines the blueprint for all accounts.
2.  **`SavAccount` (Subclass):** Implements savings-specific logic (Interest).
3.  **`CurAccount` (Subclass):** Implements current account logic (Minimum balance check & penalties).
4.  **`BankSystem` (Main Class):** Handles user input and menu navigation.

## 🚀 How to Run

### Prerequisites
Ensure you have Java installed on your machine. You can check by running:
```bash
java -version

Example Output

--- BANK MENU ---
1. Create Account
2. Deposit
...
Enter choice: 1
Enter Customer Name: John Doe
Enter Account Number: 101
Enter Initial Balance: 5000
Enter Account Type (s for Savings / c for Current): s
Savings Account created successfully!
