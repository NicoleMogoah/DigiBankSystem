package com.digibank;

public abstract class BankAccount {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected String accountType;
    
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    
    // Common methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + " | New Balance: $" + balance);
        }
    }
    
    // Abstract method - different withdrawal rules for each account type
    public abstract boolean withdraw(double amount);
    
    public void displayAccountInfo() {
        System.out.println(accountType + " Account - No: " + accountNumber + 
                         " | Holder: " + accountHolder + " | Balance: $" + balance);
    }
}