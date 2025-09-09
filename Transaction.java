// Transaction Class 
package Account_Management_System;
import java.time.LocalDateTime;                   // Used to Add Time and Date

public class Transaction {
    protected double transactionAmount;           // The amount being transacted 
    protected String transactionType;             // Transaction type can be either Deposit or Withdraw
    protected LocalDateTime transactionTime;      // Transaction Time : At which time transaction is being made
    
    // Default Constructor
    public Transaction() {}                       // Default Constructors
    
    // Constructor to make Transaction Object
    public Transaction(double amount,String t_type){   // Constructor to create the transaction 
    	this.transactionType = t_type;
    	this.transactionAmount = amount;
    	this.transactionTime = LocalDateTime.now();
    }
     
    // getters 
    public LocalDateTime getTransactionTime() { return transactionTime;}            
    public double getTransactionAmount() { return transactionAmount;}
    public String getTransactionType() { return transactionType; }
}
