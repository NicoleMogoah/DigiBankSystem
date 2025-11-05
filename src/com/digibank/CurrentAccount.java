package com.digibank;

public class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 1000.0;
    
    public CurrentAccount(String accountNumber, String accountHolder, double initialBalance) {
        super(accountNumber, accountHolder, initialBalance);
        this.accountType = "Current";
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount + " | New Balance: $" + balance);
            return true;
        } else {
            System.out.println("Withdrawal failed! Overdraft limit exceeded.");
            return false;
        }
    }
}