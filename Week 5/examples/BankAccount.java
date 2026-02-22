public class BankAccount {
    // Data Members
    public String name = "John Doe";
    public int accountNumber = 1001; // Default account number
    private double balance = 0.0;
    public char accountType = 'S'; // 'S' for Savings, 'C' for Checking
    public boolean active = true;

    // Methods (Functions) here
    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("$" + amount + " deposited successfully. New balance: $" + this.balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("$" + amount + " withdrawn successfully. New balance: $" + this.balance);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    public double getBalance() {
        return this.balance;
    }

    // Method to display account details
    public void displayAccountInfo() {
        System.out.println("\nAccount Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + balance);
        System.out.println("Account Active: " + active);
    }

    // Main Method (for testing)
    public static void main(String[] args) {
        System.out.println("This is the BankAccount class!");

        // Creating an account object
        BankAccount account1 = new BankAccount();
        // BankAccount account2 = new BankAccount();

        // Perform transactions for account 1
        account1.deposit(500); // Depositing money
        account1.withdraw(200); // Withdrawing money
        System.out.println(account1.getBalance());
        // // Perform transactions for account 2
        // account2.deposit(800);
        // account2.withdraw(250);

        // Display updated info
        account1.displayAccountInfo();
        // account2.displayAccountInfo();
    }
}