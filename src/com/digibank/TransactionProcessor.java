package com.digibank;

import java.util.ArrayList;
import java.util.List;

public class TransactionProcessor {
    private List<Transaction> allTransactions;
    
    public TransactionProcessor() {
        this.allTransactions = new ArrayList<>();
    }
    
    // === METHOD OVERLOADING (POLYMORPHISM) ===
    
    // Overload 1: Basic deposit with integer amount
    public Transaction deposit(BankAccount account, int amount) {
        return processDeposit(account, (double) amount, "USD");
    }
    
    // Overload 2: Deposit with double amount and currency
    public Transaction deposit(BankAccount account, double amount, String currency) {
        return processDeposit(account, amount, currency);
    }
    
    // Overload 3: Deposit with description
    public Transaction deposit(BankAccount account, double amount, String currency, String description) {
        Transaction transaction = processDeposit(account, amount, currency);
        // You could add description logic here
        return transaction;
    }
    
    private Transaction processDeposit(BankAccount account, double amount, String currency) {
        account.deposit(amount);
        
        String transactionId = "TXN" + System.currentTimeMillis();
        Transaction transaction = new Transaction(transactionId, account.getAccountNumber(), 
                                                "DEPOSIT", amount, "Deposit in " + currency);
        
        allTransactions.add(transaction);
        return transaction;
    }
    
    // === WITHDRAWAL METHODS ===
    public Transaction withdraw(BankAccount account, double amount) {
        boolean success = account.withdraw(amount);
        
        String transactionId = "TXN" + System.currentTimeMillis();
        String status = success ? "SUCCESS" : "FAILED";
        Transaction transaction = new Transaction(transactionId, account.getAccountNumber(), 
                                                "WITHDRAWAL", amount, "Withdrawal - " + status);
        
        allTransactions.add(transaction);
        return transaction;
    }
    
    // === TRANSFER METHOD ===
    public Transaction transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        // Check if withdrawal is possible first
        if (fromAccount.withdraw(amount)) {
            toAccount.deposit(amount);
            
            String transactionId = "TXN" + System.currentTimeMillis();
            Transaction transaction = new Transaction(transactionId, fromAccount.getAccountNumber(), 
                                                    "TRANSFER", amount, 
                                                    "Transfer to " + toAccount.getAccountNumber());
            
            allTransactions.add(transaction);
            return transaction;
        } else {
            System.out.println("Transfer failed: Insufficient funds or limit exceeded.");
            return null;
        }
    }
    
    // === GET TRANSACTIONS ===
    public List<Transaction> getTransactionsForAccount(String accountNumber) {
        List<Transaction> accountTransactions = new ArrayList<>();
        for (Transaction t : allTransactions) {
            if (t.getAccountNumber().equals(accountNumber)) {
                accountTransactions.add(t);
            }
        }
        return accountTransactions;
    }
    
    public List<Transaction> getAllTransactions() {
        return allTransactions;
    }
}