package bank.model;

import bank.enums.TransactionType;

import java.time.LocalDateTime;

public class Transaction {

    // Transaction Details
    private String transactionId;
    private TransactionType transactionType;
    private double amount;
    private LocalDateTime transactionTime;
    private String description;

    // Constructor
    public Transaction(String transactionId,
                       TransactionType transactionType,
                       double amount,
                       String description) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;

        // Automatically stores current date & time
        this.transactionTime = LocalDateTime.now();
    }

    // Getters

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }

    public String getDescription() {
        return description;
    }

    // Display Method
    public void displayTransaction() {

        System.out.println("\n===== TRANSACTION DETAILS =====");

        System.out.println("Transaction ID   : " + transactionId);
        System.out.println("Transaction Type : " + transactionType);
        System.out.println("Amount           : ₹" + amount);
        System.out.println("Date & Time      : " + transactionTime);
        System.out.println("Description      : " + description);
    }

}