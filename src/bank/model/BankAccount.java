package bank.model;


import bank.enums.AccountType;
import java.util.ArrayList;

public class BankAccount {

//    Account Details
    private String accountNumber;
    private Customer customer;
    private double balance;
    private AccountType accountType;
    private ArrayList<Transaction> transactions;

//    constructor
    public BankAccount(String accountNumber, Customer customer, AccountType accountType, double balance){
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.accountType = accountType;
        this.balance=balance;
        this.transactions = new ArrayList<>();
    }

//    Getters
    public String getAccountNumber(){
        return accountNumber;
    }
    public Customer getCustomer(){
        return customer;
    }
    public double getBalance(){
        return balance;
    }
    public AccountType getAccountType(){
        return  accountType;
    }
    public ArrayList<Transaction> getTransaction(){
        return transactions;
    }

//    Setter (sirf balance ke liye)
    public void setBalance(double balance){
        this.balance = balance;
    }

//    Display Method
    public void displayAccountDetails(){
        System.out.println("\n==== ACCOUNT DETAILS ====");
        System.out.println("Account Number : " +accountNumber);
        System.out.println("customer Name : "+ customer.getName());
        System.out.println("Account Type : "+accountType);
        System.out.println("Balance : "+balance);
    }
}
