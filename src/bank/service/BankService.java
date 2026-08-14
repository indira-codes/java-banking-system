package bank.service;

import bank.enums.AccountType;
import bank.enums.TransactionType;
import bank.model.BankAccount;
import bank.model.Customer;
import bank.model.Transaction;

import java.util.ArrayList;

public class BankService {

    private ArrayList<Customer> customers;
    private ArrayList<BankAccount> accounts;

    private int customerIdCounter = 1;
    private int accountNumberCounter = 1;
    private int transactionIdCounter = 1;

    // ==================== CONSTRUCTOR ====================

    public BankService() {
        customers = new ArrayList<>();
        accounts = new ArrayList<>();
    }

    // ==================== CREATE CUSTOMER ====================

    public Customer createCustomer(
            String name,
            String phoneNumber,
            String email,
            String address,
            String password) {

        // Generate unique customer ID
        String customerId =
                String.format("CUST%03d", customerIdCounter++);

        // Create Customer object
        Customer customer = new Customer(
                customerId,
                name,
                phoneNumber,
                email,
                address,
                password
        );

        // Store customer
        customers.add(customer);

        return customer;
    }

    // ==================== CREATE ACCOUNT ====================

    public BankAccount createAccount(
            Customer customer,
            AccountType accountType,
            double initialBalance) {

        // Check customer
        if (customer == null) {
            System.out.println("Customer does not exist.");
            return null;
        }

        // Check initial balance
        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative.");
            return null;
        }

        // Generate account number
        String accountNumber =
                String.format("ACC%03d", accountNumberCounter++);

        // Create BankAccount object
        BankAccount account = new BankAccount(
                accountNumber,
                customer,
                accountType,
                initialBalance
        );

        // Store account
        accounts.add(account);

        return account;
    }

    // ==================== DEPOSIT ====================

    public void deposit(String accountNumber, double amount) {

        // Find account
        BankAccount account = findAccount(accountNumber);

        // Account does not exist
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        // Amount validation
        if (amount <= 0) {
            System.out.println(
                    "Deposit amount must be greater than 0."
            );
            return;
        }

        // Increase balance
        account.setBalance(
                account.getBalance() + amount
        );

        // Generate transaction ID
        String transactionId =
                String.format("TXN%03d", transactionIdCounter++);

        // Create transaction
        Transaction transaction = new Transaction(
                transactionId,
                TransactionType.DEPOSIT,
                amount,
                "Cash Deposit"
        );

        // Add transaction to account history
        account.getTransaction().add(transaction);

        System.out.println(
                amount + " deposited successfully."
        );
    }

    // ==================== WITHDRAW ====================

    public void withdraw(String accountNumber, double amount) {

        // Find account
        BankAccount account = findAccount(accountNumber);

        // Account does not exist
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        // Amount validation
        if (amount <= 0) {
            System.out.println(
                    "Withdrawal amount must be greater than 0."
            );
            return;
        }

        // Balance validation
        if (amount > account.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        // Decrease balance
        account.setBalance(
                account.getBalance() - amount
        );

        // Generate transaction ID
        String transactionId =
                String.format("TXN%03d", transactionIdCounter++);

        // Create transaction
        Transaction transaction = new Transaction(
                transactionId,
                TransactionType.WITHDRAW,
                amount,
                "Cash Withdrawal"
        );

        // Add transaction to account history
        account.getTransaction().add(transaction);

        System.out.println(
                amount + " withdrawn successfully."
        );
    }

    // ==================== FIND CUSTOMER ====================

    public Customer findCustomer(String customerId) {

        for (Customer customer : customers) {

            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }

        return null;
    }

    // ==================== FIND ACCOUNT ====================

    public BankAccount findAccount(String accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    // ==================== SHOW BALANCE ====================

    public void showBalance(String accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println(
                "Current Balance: ₹" + account.getBalance()
        );
    }

    // ==================== TRANSACTION HISTORY ====================

    public void showTransactionHistory(String accountNumber) {

        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        ArrayList<Transaction> transactions =
                account.getTransaction();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println(
                "\n============ TRANSACTION HISTORY ============"
        );

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
}