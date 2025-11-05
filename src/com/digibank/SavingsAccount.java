package com.digibank;

public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 100.0;
    
    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance) {
        super(accountNumber, accountHolder, initialBalance);
        this.accountType = "Savings";
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount + " | New Balance: $" + balance);
            return true;
        } else {
            System.out.println("Withdrawal failed! Minimum balance of $" + MINIMUM_BALANCE + " required.");
            return false;
        }
    }
}