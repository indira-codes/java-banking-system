# Java Banking System

A console-based Banking System developed using **Core Java**, demonstrating Object-Oriented Programming, Collections, Enums, custom exception classes, and modular package structure.

## 📌 About the Project

The Java Banking System is a console-based application that simulates basic banking operations.

It allows users to manage bank accounts, perform transactions, check account balances, and view transaction history.

The project was built to strengthen practical understanding of **Core Java and OOP concepts** through a real-world application.

## ✨ Features

* Create a bank account
* Manage customer information
* Support different account types
* Deposit money
* Withdraw money
* Check account balance
* View transaction history
* Store and manage multiple accounts using `ArrayList`
* Use transaction types and account types through Enums
* Custom exception classes for invalid banking operations
* Search/find bank accounts

## 🛠️ Technologies & Concepts Used

* **Java**
* Core Java
* Object-Oriented Programming (OOP)
* Classes and Objects
* Encapsulation
* Collections — `ArrayList`
* Enums
* Custom Exception Classes
* Packages
* Modular Code Structure

## 📂 Project Structure

```text
src/
└── bank/
    ├── constants/
    │   └── BankConstants.java
    │
    ├── enums/
    │   ├── AccountType.java
    │   └── TransactionType.java
    │
    ├── exception/
    │   ├── InsufficientBalanceException.java
    │   └── InvalidAmountException.java
    │
    ├── model/
    │   ├── BankAccount.java
    │   ├── Customer.java
    │   └── Transaction.java
    │
    ├── service/
    │   └── BankService.java
    │
    └── Main.java
```

## 🧩 Main Components

### `BankAccount`

Represents a bank account and contains account-related information such as account number, account type, and balance.

### `Customer`

Represents the customer associated with a bank account.

### `Transaction`

Stores information about banking transactions.

### `BankService`

Contains the main business logic for banking operations such as account management, deposits, withdrawals, balance checking, and transaction history.

### Enums

`AccountType` and `TransactionType` are used to represent predefined account and transaction categories.

### Custom Exceptions

The project contains custom exception classes such as:

* `InsufficientBalanceException`
* `InvalidAmountException`

## ▶️ How to Run

1. Clone the repository.

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Make sure a compatible JDK is configured.

4. Run:

```text
src/bank/Main.java
```

5. Follow the options displayed in the console.

## 🎯 Learning Objectives

This project was created to practice:

* Designing a real-world application using Java
* Applying OOP principles
* Working with `ArrayList`
* Using Enums
* Creating custom exception classes
* Organizing code using packages
* Separating model and service responsibilities
* Managing banking transactions

## 🚀 Future Improvements

The project can be extended with:

* File-based data persistence
* JDBC and MySQL database integration
* Spring Boot REST APIs
* User authentication and authorization
* React frontend
* JWT-based authentication
* Docker deployment

## 👩‍💻 Author

**Indira Priyadarshini**

---

⭐ If you find this project useful, feel free to explore the repository and follow the development journey.
