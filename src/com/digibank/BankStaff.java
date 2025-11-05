package com.digibank;

import java.util.ArrayList;
import java.util.List;

public class BankStaff {
    private String staffId;
    private String name;
    private String email;
    private String password;
    private String role; // "MANAGER", "TELLER", etc.
    
    public BankStaff(String staffId, String name, String email, String password, String role) {
        this.staffId = staffId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
    
    // Getters
    public String getStaffId() { return staffId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    
    // Authentication
    public boolean login(String inputEmail, String inputPassword) {
        return this.email.equals(inputEmail) && this.password.equals(inputPassword);
    }
    
    // === ADMIN METHODS ===
    
    // Create new customer account
    public BankAccount createAccount(String accountType, String accountNumber, 
                                   String accountHolder, double initialBalance) {
        BankAccount account;
        if ("SAVINGS".equalsIgnoreCase(accountType)) {
            account = new SavingsAccount(accountNumber, accountHolder, initialBalance);
        } else if ("CURRENT".equalsIgnoreCase(accountType)) {
            account = new CurrentAccount(accountNumber, accountHolder, initialBalance);
        } else {
            System.out.println("Invalid account type!");
            return null;
        }
        System.out.println("Account created successfully: " + accountNumber);
        return account;
    }
    
    // Generate reports
    public void generateCustomerReport(List<Customer> customers) {
        System.out.println("\n=== CUSTOMER REPORT ===");
        System.out.println("Total Customers: " + customers.size());
        
        for (Customer customer : customers) {
            customer.displayCustomerInfo();
            System.out.println("--- Accounts ---");
            for (BankAccount account : customer.getAccounts()) {
                account.displayAccountInfo();
            }
            System.out.println("----------------");
        }
    }
    
    public void generateTransactionReport(TransactionProcessor processor) {
        System.out.println("\n=== TRANSACTION REPORT ===");
        List<Transaction> allTransactions = processor.getAllTransactions();
        System.out.println("Total Transactions: " + allTransactions.size());
        
        double totalDeposits = 0;
        double totalWithdrawals = 0;
        
        for (Transaction t : allTransactions) {
            if ("DEPOSIT".equals(t.getTransactionType())) {
                totalDeposits += t.getAmount();
            } else if ("WITHDRAWAL".equals(t.getTransactionType())) {
                totalWithdrawals += t.getAmount();
            }
        }
        
        System.out.println("Total Deposits: $" + totalDeposits);
        System.out.println("Total Withdrawals: $" + totalWithdrawals);
        System.out.println("Net Flow: $" + (totalDeposits - totalWithdrawals));
    }
    
    // Approve large withdrawals (placeholder - in real system would have more logic)
    public boolean approveLargeWithdrawal(BankAccount account, double amount) {
        if (amount > 5000) { // Example threshold
            System.out.println("Large withdrawal approved by " + name);
            return true;
        }
        return true; // Auto-approve smaller amounts
    }
    
    public void displayStaffInfo() {
        System.out.println("STAFF - ID: " + staffId + " | Name: " + name + 
                         " | Role: " + role + " | Email: " + email);
    }
}