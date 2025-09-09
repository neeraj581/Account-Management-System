// SavingsAccount child class of Account class

package Account_Management_System;
import java.time.LocalDateTime;           // Imported to Get Date and Time 
import java.util.ArrayList;               // Imported to Use ArrayList 

class SavingsAccount extends Account {
    private double interestRate = 10.0;            // Interest Rate, set as 10 percent as of now, it can be changed if you want to
    private double totalZakat;                     // total Zakat Deduction till now 
    private ArrayList<String> zakatDeductionList;  // All Zakat Deduction details
    
    
	public SavingsAccount() {}                                   // Default Constructor 
	public SavingsAccount(String accountNumber,Customer C) {     // Constructor to Create the Saving account
		super(accountNumber,C);                                  // Calling parent class function
		this.zakatDeductionList = new ArrayList<>();             // Creating new Zakat Deduction list while creating an account
	}
	
	public void setInterestRate(double newRate) { this.interestRate = newRate; }   // Function to change the interest rate if they want to 
	public double getInterestRate() { return this.interestRate; }                  // getter to get InterestRate
	
	public void calculateInterest() {                                                       // function to calculate interest amount
		double interest = (accountBalance) * (this.interestRate / 100);
		accountBalance+=interest;
		transactionList.add(new Transaction(interest,"Interest added to your balance"));    // Adding Transaction to the transaction List
        System.out.println("The interest : " + interest + " added to you account with interest rate of : "+ interestRate + "%" + " and you new balance is : " + this.accountBalance);
	}
	
	
	@Override                                   
	public boolean canWithdraw(double amount) {         // Overriding function
		return amount>0 && amount<= accountBalance;
	}
	
	@Override 
	public void makeWithdrawal(double amount) {                                    // Overriding withdraw function 
		if(this.canWithdraw(amount)) {                                             // Checking if amount can be withdraw from the account 
			accountBalance-=amount; 
			transactionList.add(new Transaction(amount, "Amount Withdrew"));       // Adding the With draw transaction 
			System.out.println("The Transaction of withdrawing the amount: " + amount + " is succesful" );
		}
		else System.out.println("Transaction failed due to invalid amount or balance is very low!");
	}
	
	@Override
    public void calculateZakat() {                                    // Overriding calculate Zakat Function
		if(this.accountBalance >= 20000) {                            // To check if balance is greater than 20000 to deduct Zakat
			double zakat = (this.accountBalance * 2.5) / 100;         // Zakat calculating Formula
			this.accountBalance-=zakat;
			this.totalZakat+=zakat;            
			zakatDeductionList.add("The Zakat amount: " + zakat + "got deducted from your account! on " + LocalDateTime.now());   // Adding into Deduction List to track of all the deductions
			transactionList.add(new Transaction(zakat,"Zakat Deducted"));                                                         // Adding in the transaction List 
			System.out.println("The Zakat of amount: " + zakat + "got deducted from your account and your remaining balance is :" + this.accountBalance);
		}
		else System.out.println("Zakat not applicable!");
	}
	
	@Override
	public void displayAllDeductions() {                             // Overriding Function to display all the Deductions
		System.out.println("----- Deductions made from this account-----");
		System.out.println("Customer Name : "+ this.customer.getName());
		System.out.println(("Account Number : " + this.accountNumber));
		System.out.println("The total Zakat deduction details are here : ");
		if(!this.zakatDeductionList.isEmpty()) {
			for(String d : zakatDeductionList) {
				System.out.println(d);
			}
			System.out.println("The total Zakat Deducted as of yet: " +totalZakat);
		}
		else System.out.println("No deductions made as of yet!");
	}
}
