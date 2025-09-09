 // Customer class to make the object of Customer

package Account_Management_System;

public class Customer {
    protected String Name;           // Customer Name 
    protected String Address;        // Customer Home Address
    protected String Phone_Number;   // Customer Mobile Number 
    protected Account account;       // Customer Account ( Can be either Savings or checking Account at a time)
    
    // Default Constructor for Customer Class
    public Customer() {}  
    
    // Constructor to create the Customer object with specific details
    public Customer(String name, String address, String PN, Account Acc) {
    	this.Name = name;
    	this.Address = address;
    	this.Phone_Number = PN;
    	this.account = Acc;
    }
    
    // Setters
    public void setName(String name) { this.Name = name;}
    public void setAddress(String address) { this.Address = address;}
    public void setPhoneNumber(String phoneNumber) { this.Phone_Number = phoneNumber;}
    
    //getters
    public String getName() { return Name;}
    public String getAddress() { return Address;}
    public String getPhoneNumber() {return Phone_Number;}
    
    // Public Function to print the customer Details 
    public void printCustomerDetails() {
    	System.out.println("------Customer Details------");
        System.out.println("Customer Name:          "+ Name);          // Printing Customer Details
        System.out.println("Customer Address:       "+ Address);       // Printing Customer Address
        System.out.println("Customer Phone Number:  "+Phone_Number);   // Printing Customer Phone Number
    }
}