package com.digibank;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String password;
    private List<BankAccount> accounts;
    private List<Transaction> transactionHistory;
    
    public Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.accounts = new ArrayList<>();
        this.transactionHistory = new ArrayList<>();
    }
    
    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public List<BankAccount> getAccounts() { return accounts; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }
    
    // Methods
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }
    
    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }
    
    public boolean login(String inputEmail, String inputPassword) {
        return this.email.equals(inputEmail) && this.password.equals(inputPassword);
    }
    
    public void displayCustomerInfo() {
        System.out.println("Customer: " + name + " | ID: " + customerId + " | Email: " + email);
        System.out.println("Accounts: " + accounts.size());
    }
}