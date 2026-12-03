//Question 1: (a)- Class: A class is a blueprint or template used to create objects. 
// For example, BankAccount defines the account holder's name, account number and balance.

// Object: An object is an instance of a class with specific values. 
// For example, John's bank account and Mary's bank account.

 public class BankAccount {
    String accountNumber;
    String ownerName;
    double balance;

    // Constructor
    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {
        balance = balance + amount;
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    // Print account details
    void printDetails() {
        System.out.printf("Account Number: %s\n Owner Name: %s\n Balance: %.2f\n", accountNumber, ownerName, balance);
    }


}