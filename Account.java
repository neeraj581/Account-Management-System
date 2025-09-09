package Account_Management_System;
import java.time.LocalDateTime;                         // For Importing Date and Time 
import java.util.ArrayList;                             // Used for Importing Array List

abstract class Account {
protected String accountNumber;                        	// Account Number
	protected double accountBalance;     				// Account Balance
	protected LocalDateTime accountOpeningTime;   		// Account Creation Time
	protected ArrayList<Transaction> transactionList;   // List of Transaction Made on Account
	protected Customer customer;
	
	public Account() {};                                // Default Constructor
	public Account(String accountnumber, Customer C) {    // Constructor to Create an account
		this.accountNumber = accountnumber;             // specifies the account Number
		this.customer = C;                              // Customer whom account is being opened 
		this.accountOpeningTime = LocalDateTime.now();  // Extracting time and storing in the account creation time
		this.transactionList = new ArrayList<>();       // List of transactions
	}
	
	// setter and getters 
	public void setAccountNumber(String accountnumber) { this.accountNumber = accountnumber;}   // setter to set Account Number
	public LocalDateTime getAccountOpeningTime() {return accountOpeningTime;}                   // getter to get Account Opening Time
	public double getBalance() {return accountBalance;}                                         // Getter to get Account balance 
	public String getAccountNumber() { return accountNumber;}                                   // Getter to get Account Number
	 
	
	// Function to deposit the balance or any amount in account 
	public void makeDeposit(double amount) {   
		if(amount <= 0.0) {                              // Checks is the amount is sufficient or valid to deposit
			System.out.println("This amount is invalid. Kindly try again, Thankyou!");
		}
		else {
			// logic to deposit the balance in account
			accountBalance+=amount;
			System.out.println("The amount : "+amount+ " is successfully deposited in your account with account number : "+accountNumber+  "on : " + LocalDateTime.now() + " and You currect balance is : " + accountBalance);
			this.transactionList.add(new Transaction(amount,"Deposit"));          // Adding the transaction in the transaction List 
		}
	}

	public void checkBalance() {                        // function to check the balance of account
		System.out.println("Your currect account balance is : "+ accountBalance);
	}
	
	
	// Function to Printing the AccountStatement 
	public void printStatement() {
		System.out.println("-----STATEMENT--------");
	    customer.printCustomerDetails();                        // Printing Customer Details
	    System.out.println("-----Account Details-----");
		System.out.println("Account number : "+ accountNumber);
		System.out.println("Account Balance : "+ accountBalance);
		System.out.println("Account Created on : " + accountOpeningTime);
		System.out.println("------Transactions------");        // Printing Account transactions made on it
		if(transactionList.isEmpty()) System.out.println("No Transactions made as of Yet!");
		else {
		}
		System.out.println("---END OF STATEMENT---");
	}
	
	// Function to transfer the amount from one account to another account 
	public boolean transferAmount(Account beneficiaryAccount,double amount) {
		// beneficiaryAccount = The account in which amount will be transferred
		// Amount = The amount being transfered 
		
		if(amount>0 && canWithdraw(amount)) {                 // check if the amount is valid and can be withdrew
			this.accountBalance -= amount;                    // removing that amount from which transfer is being made
			beneficiaryAccount.accountBalance+=amount;        // adding the balance into account 
			this.transactionList.add(new Transaction(amount,"transfered the amount"));     // Adding the transaction from which transfer is being made
			beneficiaryAccount.transactionList.add(new Transaction(amount,"Someone Transfered to your account."));  // Adding the transaction to which transfer is being made
			System.out.println("The amount:" + amount + "Successfully transfered to " + beneficiaryAccount.accountNumber);
			return true;
		}
		else {
			System.out.println("Transaction Unsuccessful, Please check the account number or Amount again! Thankyou.");
			return false;
		}
	}
	
	// abstract function that are going to be used in child classes 
	public abstract void makeWithdrawal(double amount);
	public abstract boolean canWithdraw(double amount);
	public abstract void displayAllDeductions();
	public abstract void calculateZakat();
}

