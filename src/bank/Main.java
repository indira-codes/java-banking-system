package bank;

import bank.enums.AccountType;
import bank.model.BankAccount;
import bank.model.Customer;
import bank.service.BankService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BankService bankService = new BankService();

        while (true) {

            System.out.println("\n================================");
            System.out.println("        BANKING SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // ================= CREATE CUSTOMER =================

                case 1:

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter phone number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    Customer customer =
                            bankService.createCustomer(
                                    name,
                                    phoneNumber,
                                    email,
                                    address,
                                    password
                            );

                    System.out.println(
                            "\nCustomer created successfully!"
                    );

                    System.out.println(
                            "Customer ID: "
                                    + customer.getCustomerId()
                    );

                    break;


                // ================= CREATE ACCOUNT =================

                case 2:

                    System.out.print("Enter Customer ID: ");
                    String customerId = scanner.nextLine();

                    Customer existingCustomer =
                            bankService.findCustomer(customerId);

                    if (existingCustomer == null) {
                        System.out.println(
                                "Customer not found."
                        );
                        break;
                    }

                    System.out.println("\nSelect Account Type:");
                    System.out.println("1. SAVINGS");
                    System.out.println("2. CURRENT");

                    System.out.print("Enter choice: ");
                    int accountChoice = scanner.nextInt();

                    AccountType accountType;

                    if (accountChoice == 1) {
                        accountType = AccountType.SAVINGS;
                    } else if (accountChoice == 2) {
                        accountType = AccountType.CURRENT;
                    } else {
                        System.out.println(
                                "Invalid account type."
                        );
                        break;
                    }

                    System.out.print(
                            "Enter initial balance: "
                    );

                    double initialBalance =
                            scanner.nextDouble();

                    BankAccount account =
                            bankService.createAccount(
                                    existingCustomer,
                                    accountType,
                                    initialBalance
                            );

                    if (account != null) {

                        System.out.println(
                                "\nAccount created successfully!"
                        );

                        System.out.println(
                                "Account Number: "
                                        + account.getAccountNumber()
                        );
                    }

                    break;


                // ================= DEPOSIT =================

                case 3:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String depositAccountNumber =
                            scanner.nextLine();

                    System.out.print(
                            "Enter amount to deposit: "
                    );

                    double depositAmount =
                            scanner.nextDouble();

                    bankService.deposit(
                            depositAccountNumber,
                            depositAmount
                    );

                    break;


                // ================= WITHDRAW =================

                case 4:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String withdrawAccountNumber =
                            scanner.nextLine();

                    System.out.print(
                            "Enter amount to withdraw: "
                    );

                    double withdrawAmount =
                            scanner.nextDouble();

                    bankService.withdraw(
                            withdrawAccountNumber,
                            withdrawAmount
                    );

                    break;


                // ================= BALANCE =================

                case 5:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String balanceAccountNumber =
                            scanner.nextLine();

                    bankService.showBalance(
                            balanceAccountNumber
                    );

                    break;


                // ================= TRANSACTION HISTORY =================

                case 6:

                    System.out.print(
                            "Enter Account Number: "
                    );

                    String historyAccountNumber =
                            scanner.nextLine();

                    bankService.showTransactionHistory(
                            historyAccountNumber
                    );

                    break;


                // ================= EXIT =================

                case 7:

                    System.out.println(
                            "Thank you for using Banking System!"
                    );

                    scanner.close();
                    return;


                // ================= INVALID =================

                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }
        }
    }
}