package com.digibank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Customer> customers = new ArrayList<>();
    private static List<BankStaff> staffMembers = new ArrayList<>();
    private static TransactionProcessor transactionProcessor = new TransactionProcessor();
    private static Scanner scanner = new Scanner(System.in);
    private static Object currentUser = null; // Can be Customer or BankStaff
    
    public static void main(String[] args) {
        initializeSampleData();
        showWelcomeMenu();
    }
    
    // === INITIALIZATION ===
    private static void initializeSampleData() {
        System.out.println("=== DIGIBANK SYSTEM INITIALIZATION ===\n");
        
        // Create sample bank staff
        staffMembers.add(new BankStaff("S001", "John Manager", "john@digibank.com", "admin123", "MANAGER"));
        staffMembers.add(new BankStaff("S002", "Sarah Teller", "sarah@digibank.com", "staff123", "TELLER"));
        
        // Create sample customers
        Customer customer1 = new Customer("C001", "Alice Johnson", "alice@email.com", "pass123");
        Customer customer2 = new Customer("C002", "Bob Wilson", "bob@email.com", "pass456");
        
        // Create sample accounts
        SavingsAccount savingsAcc = new SavingsAccount("ACC1001", "Alice Johnson", 1500.00);
        CurrentAccount currentAcc = new CurrentAccount("ACC1002", "Bob Wilson", 3000.00);
        
        // Link accounts to customers
        customer1.addAccount(savingsAcc);
        customer2.addAccount(currentAcc);
        
        customers.add(customer1);
        customers.add(customer2);
        
        // Create sample transactions
        transactionProcessor.deposit(savingsAcc, 500.0, "USD");
        transactionProcessor.withdraw(savingsAcc, 200.0);
        transactionProcessor.deposit(currentAcc, 1000.0, "USD");
        
        System.out.println("Sample data created:");
        System.out.println("- 2 Bank Staff members");
        System.out.println("- 2 Customers with accounts");
        System.out.println("- Sample transactions\n");
    }
    
    // === WELCOME & LOGIN MENU ===
    private static void showWelcomeMenu() {
        while (true) {
            System.out.println("=== DIGIBANK CORE BANKING SYSTEM ===");
            System.out.println("1. Customer Login");
            System.out.println("2. Bank Staff Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    customerLogin();
                    break;
                case 2:
                    staffLogin();
                    break;
                case 3:
                    System.out.println("Thank you for using DigiBank. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    // === LOGIN METHODS ===
    private static void customerLogin() {
        System.out.println("\n=== CUSTOMER LOGIN ===");
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        for (Customer customer : customers) {
            if (customer.login(email, password)) {
                currentUser = customer;
                System.out.println("Login successful! Welcome, " + customer.getName() + "!");
                showCustomerMenu();
                return;
            }
        }
        System.out.println("Login failed. Invalid email or password.");
    }
    
    private static void staffLogin() {
        System.out.println("\n=== BANK STAFF LOGIN ===");
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        for (BankStaff staff : staffMembers) {
            if (staff.login(email, password)) {
                currentUser = staff;
                System.out.println("Login successful! Welcome, " + staff.getName() + "!");
                showStaffMenu();
                return;
            }
        }
        System.out.println("Login failed. Invalid email or password.");
    }
    
    // === CUSTOMER MENU ===
    private static void showCustomerMenu() {
        Customer customer = (Customer) currentUser;
        
        while (currentUser != null) {
            System.out.println("\n=== CUSTOMER DASHBOARD ===");
            System.out.println("1. View Accounts & Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Transfer Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. My Profile");
            System.out.println("7. Logout");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewCustomerAccounts(customer);
                    break;
                case 2:
                    depositFunds(customer);
                    break;
                case 3:
                    withdrawFunds(customer);
                    break;
                case 4:
                    transferMoney(customer);
                    break;
                case 5:
                    viewTransactionHistory(customer);
                    break;
                case 6:
                    customer.displayCustomerInfo();
                    break;
                case 7:
                    logout();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    // === BANK STAFF MENU ===
    private static void showStaffMenu() {
        BankStaff staff = (BankStaff) currentUser;
        
        while (currentUser != null) {
            System.out.println("\n=== BANK STAFF DASHBOARD ===");
            System.out.println("1. View All Customers");
            System.out.println("2. Create New Account");
            System.out.println("3. Generate Customer Report");
            System.out.println("4. Generate Transaction Report");
            System.out.println("5. View All Transactions");
            System.out.println("6. My Profile");
            System.out.println("7. Logout");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllCustomers();
                    break;
                case 2:
                    createNewAccount(staff);
                    break;
                case 3:
                    staff.generateCustomerReport(customers);
                    break;
                case 4:
                    staff.generateTransactionReport(transactionProcessor);
                    break;
                case 5:
                    viewAllTransactions();
                    break;
                case 6:
                    staff.displayStaffInfo();
                    break;
                case 7:
                    logout();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    // === CUSTOMER OPERATIONS ===
    private static void viewCustomerAccounts(Customer customer) {
        System.out.println("\n--- YOUR ACCOUNTS ---");
        if (customer.getAccounts().isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        
        for (BankAccount account : customer.getAccounts()) {
            account.displayAccountInfo();
        }
    }
    
    private static void depositFunds(Customer customer) {
        viewCustomerAccounts(customer);
        if (customer.getAccounts().isEmpty()) return;
        
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        System.out.print("Enter amount to deposit: ");
        double amount = getDoubleInput();
        
        BankAccount account = findAccountByNumber(customer, accNumber);
        if (account != null) {
            // Demonstrate METHOD OVERLOADING - using different deposit methods
            if (amount == (int) amount) {
                transactionProcessor.deposit(account, (int) amount); // Overload 1
            } else {
                transactionProcessor.deposit(account, amount, "USD"); // Overload 2
            }
            customer.addTransaction(new Transaction("TXN" + System.currentTimeMillis(), 
                                                  accNumber, "DEPOSIT", amount, "Customer deposit"));
        } else {
            System.out.println("Account not found.");
        }
    }
    
    private static void withdrawFunds(Customer customer) {
        viewCustomerAccounts(customer);
        if (customer.getAccounts().isEmpty()) return;
        
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        System.out.print("Enter amount to withdraw: ");
        double amount = getDoubleInput();
        
        BankAccount account = findAccountByNumber(customer, accNumber);
        if (account != null) {
            transactionProcessor.withdraw(account, amount);
            customer.addTransaction(new Transaction("TXN" + System.currentTimeMillis(), 
                                                  accNumber, "WITHDRAWAL", amount, "Customer withdrawal"));
        } else {
            System.out.println("Account not found.");
        }
    }
    
    private static void transferMoney(Customer customer) {
        viewCustomerAccounts(customer);
        if (customer.getAccounts().isEmpty()) return;
        
        System.out.print("Enter YOUR account number: ");
        String fromAccNumber = scanner.nextLine();
        System.out.print("Enter RECIPIENT account number: ");
        String toAccNumber = scanner.nextLine();
        System.out.print("Enter amount to transfer: ");
        double amount = getDoubleInput();
        
        BankAccount fromAccount = findAccountByNumber(customer, fromAccNumber);
        BankAccount toAccount = findAccountByNumber(toAccNumber);
        
        if (fromAccount != null && toAccount != null) {
            transactionProcessor.transfer(fromAccount, toAccount, amount);
            customer.addTransaction(new Transaction("TXN" + System.currentTimeMillis(), 
                                                  fromAccNumber, "TRANSFER", amount, 
                                                  "Transfer to " + toAccNumber));
        } else {
            System.out.println("One or both accounts not found.");
        }
    }
    
    private static void viewTransactionHistory(Customer customer) {
        System.out.println("\n--- YOUR TRANSACTION HISTORY ---");
        if (customer.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        for (Transaction transaction : customer.getTransactionHistory()) {
            transaction.displayTransaction();
        }
    }
    
    // === STAFF OPERATIONS ===
    private static void viewAllCustomers() {
        System.out.println("\n--- ALL CUSTOMERS ---");
        for (Customer customer : customers) {
            customer.displayCustomerInfo();
        }
    }
    
    private static void createNewAccount(BankStaff staff) {
        System.out.println("\n--- CREATE NEW ACCOUNT ---");
        
        // Find or create customer
        System.out.print("Enter customer email: ");
        String email = scanner.nextLine();
        
        Customer customer = findCustomerByEmail(email);
        if (customer == null) {
            System.out.println("Customer not found. Please register customer first.");
            return;
        }
        
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        System.out.print("Enter account type (SAVINGS/CURRENT): ");
        String accType = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = getDoubleInput();
        
        BankAccount newAccount = staff.createAccount(accType, accNumber, customer.getName(), initialDeposit);
        if (newAccount != null) {
            customer.addAccount(newAccount);
            System.out.println("Account successfully linked to customer.");
        }
    }
    
    private static void viewAllTransactions() {
        System.out.println("\n--- ALL TRANSACTIONS ---");
        List<Transaction> allTransactions = transactionProcessor.getAllTransactions();
        
        if (allTransactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        for (Transaction transaction : allTransactions) {
            transaction.displayTransaction();
        }
    }
    
    // === UTILITY METHODS ===
    private static BankAccount findAccountByNumber(Customer customer, String accountNumber) {
        for (BankAccount account : customer.getAccounts()) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    private static BankAccount findAccountByNumber(String accountNumber) {
        for (Customer customer : customers) {
            for (BankAccount account : customer.getAccounts()) {
                if (account.getAccountNumber().equals(accountNumber)) {
                    return account;
                }
            }
        }
        return null;
    }
    
    private static Customer findCustomerByEmail(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }
    
    private static void logout() {
        if (currentUser instanceof Customer) {
            System.out.println("Logging out customer: " + ((Customer) currentUser).getName());
        } else if (currentUser instanceof BankStaff) {
            System.out.println("Logging out staff: " + ((BankStaff) currentUser).getName());
        }
        currentUser = null;
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a decimal number: ");
            }
        }
    }
}