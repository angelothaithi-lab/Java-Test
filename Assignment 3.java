package banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        this("000000", "Unknown", "Savings", 0.0);
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
                (!accountType.equalsIgnoreCase("Savings") &&
                 !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }

        this.accountType = accountType.substring(0, 1).toUpperCase()
                + accountType.substring(1).toLowerCase();
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Balance: %.2f%n", balance);
    }
}

package banking;

public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(
                "1001",
                "Amina Hassan",
                "Savings",
                5000.00
        );

        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("1002");
        account2.setAccountHolder("Brian Otieno");
        account2.setAccountType("Current");

        System.out.println(account1.getAccountHolder());
        System.out.println(account1.getBalance());

        account1.deposit(1500.00);
        account1.withdraw(800.00);

        account2.deposit(2000.00);
        account2.withdraw(500.00);

        boolean invalidDeposit = account1.deposit(-100.00);
        boolean invalidWithdrawal = account2.withdraw(5000.00);

        System.out.println("Invalid deposit accepted: " + invalidDeposit);
        System.out.println("Invalid withdrawal accepted: " + invalidWithdrawal);

        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}