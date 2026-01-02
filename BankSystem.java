import java.util.Scanner;

abstract class Account {
    protected String customerName;
    protected int accountNumber;
    protected String accountType;
    protected double balance;

    public Account(String customerName, int accountNumber, String accountType, double balance) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ". Updated Balance: " + balance);
    }

    public abstract void withdraw(double amount);

    public void displayBalance() {
        System.out.println("Account Holder: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}


class SavAccount extends Account {
    private double interestRate = 0.05; 

    public SavAccount(String customerName, int accountNumber, double balance) {
        super(customerName, accountNumber, "Savings", balance);
    }

    public void computeAndDepositInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest Deposited: " + interest + ". Updated Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". Updated Balance: " + balance);
        }
    }
}


class CurAccount extends Account {
    private double minBalance = 1000;   
    private double penalty = 200;       

    public CurAccount(String customerName, int accountNumber, double balance) {
        super(customerName, accountNumber, "Current", balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". Updated Balance: " + balance);
            checkMinimumBalance();
        }
    }

    private void checkMinimumBalance() {
        if (balance < minBalance) {
            balance -= penalty;
            System.out.println("Balance below minimum. Penalty imposed: " + penalty + 
                               ". Updated Balance: " + balance);
        }
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] accounts = new Account[100]; // Array to store accounts
        int count = 0;

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Balance");
            System.out.println("5. Compute Interest (Savings Only)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Enter Account Type (s for Savings / c for Current): ");
                    char type = sc.next().charAt(0);

                    if (type == 's' || type == 'S') {
                        accounts[count++] = new SavAccount(name, accNo, bal);
                        System.out.println("Savings Account created successfully!");
                    } else if (type == 'c' || type == 'C') {
                        accounts[count++] = new CurAccount(name, accNo, bal);
                        System.out.println("Current Account created successfully!");
                    } else {
                        System.out.println("Invalid account type!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    Account accDeposit = findAccount(accounts, count, accNo);
                    if (accDeposit != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double dep = sc.nextDouble();
                        accDeposit.deposit(dep);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    Account accWithdraw = findAccount(accounts, count, accNo);
                    if (accWithdraw != null) {
                        System.out.print("Enter Withdrawal Amount: ");
                        double wd = sc.nextDouble();
                        accWithdraw.withdraw(wd);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    Account accDisplay = findAccount(accounts, count, accNo);
                    if (accDisplay != null) {
                        accDisplay.displayBalance();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    Account accInterest = findAccount(accounts, count, accNo);
                    if (accInterest != null && accInterest instanceof SavAccount) {
                        ((SavAccount) accInterest).computeAndDepositInterest();
                    } else {
                        System.out.println("Interest applicable only for Savings Accounts!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    private static Account findAccount(Account[] accounts, int count, int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber() == accNo) {
                return accounts[i];
            }
        }
        return null;
    }
}

