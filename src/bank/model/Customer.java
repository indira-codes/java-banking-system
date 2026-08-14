package bank.model;

import java.net.StandardSocketOptions;

public class Customer {
//    Customer Details
    private String customerId;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    private String password;


//    Parameterized constructor
    public Customer(String customerId, String name, String phoneNumber, String email, String address, String password) {
        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.password = password;
    }

//    Getters
    public String getCustomerId(){
        return customerId;
    }

    public String getName(){
        return name;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String getEmail(){
        return email;
    }

    public String getAddress(){
        return address;
    }
    public String getPassword(){
        return  password;
    }

//    setters
    public void setName(String name){
        this.name=name;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public  void setEmail(String email){
        this.email = email;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public void setPassword(String password){
        this.password = password;
    }

//    Display customer details
    public void displayCustomer(){
        System.out.println("/n==== CUSTOMER DETAILS =====");
        System.out.println("Customer ID : " +customerId );
        System.out.println("Name : " +name);
        System.out.println("Phone : " +phoneNumber);
        System.out.println("Email : " +email);
        System.out.println("Address : "+address);
    }
}
