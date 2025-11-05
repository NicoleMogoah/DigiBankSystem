package com.digibank;

public class BankSystemTest {
    
    public static void main(String[] args) {
        System.out.println("=== DIGIBANK UNIT TESTS ===\n");
        
        testSavingsAccount();
        testCurrentAccount();
        testTransactionProcessor();
        testCustomerOperations();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    // Test 1: Savings Account Withdrawal Rules
    public static void testSavingsAccount() {
        System.out.println("TEST 1: Savings Account Withdrawal Rules");
        SavingsAccount savings = new SavingsAccount("TEST001", "Test User", 200.0);
        
        // Test valid withdrawal
        boolean result1 = savings.withdraw(50.0);
        System.out.println("Withdraw $50 from $200: " + (result1 ? "PASS" : "FAIL"));
        
        // Test invalid withdrawal (below minimum balance)
        boolean result2 = savings.withdraw(150.0); // Would leave $0, but minimum is $100
        System.out.println("Withdraw $150 from $150 (should fail): " + (!result2 ? "PASS" : "FAIL"));
        
        // Test balance after operations
        System.out.println("Final balance: $" + savings.getBalance() + " (Expected: $150.0)");
        System.out.println("Savings Test: " + (savings.getBalance() == 150.0 ? "PASS" : "FAIL") + "\n");
    }
    
    // Test 2: Current Account Overdraft
    public static void testCurrentAccount() {
        System.out.println("TEST 2: Current Account Overdraft Limit");
        CurrentAccount current = new CurrentAccount("TEST002", "Test User", 100.0);
        
        // Test valid withdrawal with overdraft
        boolean result1 = current.withdraw(150.0); // Should go to -$50
        System.out.println("Withdraw $150 from $100 (using overdraft): " + (result1 ? "PASS" : "FAIL"));
        
        // Test exceeding overdraft limit
        boolean result2 = current.withdraw(1000.0); // Would exceed $1000 overdraft limit
        System.out.println("Withdraw $1000 from -$50 (should fail): " + (!result2 ? "PASS" : "FAIL"));
        
        System.out.println("Current Account Test: " + (current.getBalance() == -50.0 ? "PASS" : "FAIL") + "\n");
    }
    
    // Test 3: Transaction Processor Method Overloading
    public static void testTransactionProcessor() {
        System.out.println("TEST 3: Transaction Processor Method Overloading");
        TransactionProcessor processor = new TransactionProcessor();
        SavingsAccount testAccount = new SavingsAccount("TEST003", "Test User", 100.0);
        
        // Test overloaded deposit methods
        Transaction t1 = processor.deposit(testAccount, 50); // int amount
        Transaction t2 = processor.deposit(testAccount, 75.5, "USD"); // double amount with currency
        
        System.out.println("Method overload test - int deposit: " + (t1 != null ? "PASS" : "FAIL"));
        System.out.println("Method overload test - double deposit: " + (t2 != null ? "PASS" : "FAIL"));
        System.out.println("Final balance: $" + testAccount.getBalance() + " (Expected: $225.5)");
        System.out.println("Transaction Processor Test: " + (testAccount.getBalance() == 225.5 ? "PASS" : "FAIL") + "\n");
    }
    
    // Test 4: Customer Operations
    public static void testCustomerOperations() {
        System.out.println("TEST 4: Customer Account Management");
        Customer customer = new Customer("TEST004", "Test Customer", "test@email.com", "password");
        SavingsAccount account1 = new SavingsAccount("ACC001", "Test Customer", 500.0);
        CurrentAccount account2 = new CurrentAccount("ACC002", "Test Customer", 1000.0);
        
        // Test adding accounts
        customer.addAccount(account1);
        customer.addAccount(account2);
        
        System.out.println("Customer has " + customer.getAccounts().size() + " accounts (Expected: 2)");
        System.out.println("Customer accounts test: " + (customer.getAccounts().size() == 2 ? "PASS" : "FAIL"));
        
        // Test transaction history
        Transaction transaction = new Transaction("TXN001", "ACC001", "DEPOSIT", 100.0, "Test transaction");
        customer.addTransaction(transaction);
        
        System.out.println("Transaction history count: " + customer.getTransactionHistory().size() + " (Expected: 1)");
        System.out.println("Transaction history test: " + (customer.getTransactionHistory().size() == 1 ? "PASS" : "FAIL") + "\n");
    }
}