// Check Account Child class of Account

package Account_Management_System; 
import java.util.ArrayList;               // Imported to Use ArrayList 

class CheckingAccount extends Account{
	private static double overDraftLimit = 5000.0;                                                 // OverDraft Limit
	private static double transactionFee = 10.0;												   // Transaction fees
	private static double numberOfFreeTransactions = 2;											   // Number of Free Transactions
	private int transaction_count = 0;															   // Number of transactions
	private double totaLTransactionFees;														   // Total Transaction Fees charged
	private ArrayList<String> deductionList;
	
	public CheckingAccount() {}                                                                   // Default Constructor
		
	public CheckingAccount(String AccNum, Customer C) {											  // constructor to create Checking account;
		super(AccNum,C);                                                                          // Calling parent class function
		this.deductionList = new ArrayList<>();                                                   // Creating new Deduction list
	}
	
	@Override
	public boolean canWithdraw(double amount) {                                                   // Function to check if amount can be withdraw or not 
		return amount > 0 && (accountBalance-amount) >= -overDraftLimit;                          // Logic to check if the amount they want to withdraw exceeds over draft limit or not
	} 
	
	@Override
	public void makeDeposit(double amount){                                                       // Override function to make deposit according to checking account
		if(amount > 0) {
			this.accountBalance+=amount;
			this.transaction_count++;			
		    double fees = 0.0;
			if(this.transaction_count > numberOfFreeTransactions) {                              // checking if transaction count exceeds free transaction to apply fee onn that
				fees = transactionFee;                           
				this.accountBalance -= fees;                                                    // deducting fees from account 
				this.totaLTransactionFees+=fees;                                               
				this.deductionList.add("Transaction Fees charged: " + fees);                     // adding that fee deduction into deduction list to keep track of deductions
			}
			this.transactionList.add(new Transaction(amount,"Amount Depositted"));              // adding that transaction in Transaction list to keep track of transactions
			System.out.println("Amount : " + amount + "Deposited in your account");	
			if(fees > 0.0) System.out.println("Transition Fees : " + fees + "Charged");         
			System.out.println("The balance after depositing: "+ amount+ "is : " + this.accountBalance); 
		}
		else System.out.println("Amount you want to deposit is Invalid!");                   // Printing out if the deposit failed due to amount invalid
	} 
	
	@Override
	public void makeWithdrawal(double amount){                                                 
		if(amount > 0 && this.canWithdraw(amount)){
			this.accountBalance-=amount;
			this.transaction_count ++;
			double fee = 0;
			if(this.transaction_count > numberOfFreeTransactions) {
				fee = transactionFee;
				accountBalance-=fee;
				totaLTransactionFees+=fee;
				this.deductionList.add("Transaction fees charged: " + fee);
			}
		    this.transactionList.add(new Transaction(amount,"this amount withdrew"));
		    if(fee > 0) 
		    	System.out.println("Transaction fees charged : "+ fee);
		    System.out.println("Total Balance After Depositiing" + accountBalance);
		}
		else {
			System.out.println("Transaction failed!");
		}
	}
	
	@Override
	public void calculateZakat(){
		System.out.println("Zakat won't be deducted from Checking Account");                   // Zakat is not applicable on Checking account
	}
	
	@Override
	public void displayAllDeductions()                                                       // Overriding function to display all fee deductions made on account
	{ 
		System.out.println("-----Checking Account Deduction List-----");
		System.out.println("Account Number : " + this.accountNumber);
		System.out.println("Account Holder Name: " + customer.getName());
		System.out.println("Total transaction fees: "+ totaLTransactionFees + "Below are the details");
		if(this.deductionList.isEmpty()) {
			System.out.println("No deductions as of yet!");
		}
		else {
			for(String d :this.deductionList) {
				System.out.println(d);
			}
		}
	}
}

