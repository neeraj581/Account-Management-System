package Account_Management_System;
import java.util.ArrayList;                // Imported to Use Array List 
import java.util.Scanner;                  // Imported to take Input

public class Main{
	private static ArrayList<Account> accountsList = new ArrayList<>();              // ArrayList to keep track of accounts 
	private static ArrayList<Customer> customerList = new ArrayList<>();             // ArrayList to keep track of Customers
	private static Scanner scanner = new Scanner(System.in);                         // Scanner to take input
	private static int startingAccountNumber = 100;                                  // Starting account number, when the account will be created then their numbers will be starting from here
	
	private static void displayMainMenu() {                                          // Display Menu function 
		System.out.println("## MAIN MENU ##");                                       // Below are the options
	    System.out.println("1. Open New Account: ");
	    System.out.println("2. Close Account: ");
	    System.out.println("3. Login to Account: ");
	    System.out.println("4. Set Interest Rate(Savings Account)");
	    System.out.println("5. Display All Accounts");
	    System.out.println("6. Display All Deductions");
        System.out.println("7. Exit");
        System.out.print("Enter the option: ");
	}
	
	private static void openNewAccount() {                                         // Function to open New account
		System.out.println("### Opening New Account ###");
		System.out.print("Enter the Customer Name: ");                            // Getting input Customer Name
		scanner.nextLine(); 
		String name = scanner.nextLine();
		System.out.print("Enter the Address : ");                                 // Getting input Customer's Address
		String address = scanner.nextLine();
		System.out.print("Enter the phone number: ");                             // Getting input Phone Number
		String phone_no = scanner.nextLine();
		
		System.out.println("Select the account type that you want to create");      // Options to chose which account User want to create
		System.out.println("1. Checking Account");
		System.out.println("2. Savings Account");
		System.out.print("Enter the option: ");
		
		int acc_type = getInt();
		String acc_num = String.valueOf(++startingAccountNumber);                 // Setting account number in series wise 
		
		Account newAcc = null;
		
		if(acc_type == 1)  
			newAcc = new CheckingAccount(acc_num,null);                         // Creating Checking Account
		else if(acc_type == 2)
		    newAcc = new SavingsAccount(acc_num,null);                         // Creating Savings Account
		else {
			System.out.println("Invalid Number");
			return;
		}
		 Customer customer = new Customer(name,address,phone_no,newAcc);      // Creating Customer Object
		 newAcc.customer = customer; 
		 
		 System.out.print("Deposit the Initial Amount: ");                   // Getting input the amount they want to deposit while creating account
		 double amount = getDouble();
		 if(amount > 0) newAcc.makeDeposit(amount);
		 
		 accountsList.add(newAcc);                                         // Adding account to account list
		 customerList.add(customer);									   // Adding customer to customer list
		  	
		 System.out.println("Account Created!");    
		 System.out.println("Your Account Number is: "+ acc_num);
		 System.out.println("Your Account Type is : "+ (acc_type == 1 ? "Checking" : "Savings"));
	}
	
	private static void closeAccount() {                                 // Function to close the account 
		System.out.println("### Closing the Account ###");    
		System.out.print("Enter your account Number: ");                  // Getting account number input they want to close 
		scanner.nextLine(); 
		String acc_num = scanner.nextLine();
		
		Account closingAccount = isAccount(acc_num);                     // checking if that account even exists before going on to the next requirements 
		if(closingAccount != null) {
			System.out.println("Customer's Name : " + closingAccount.customer.getName());
			System.out.println("Account Number: "+ closingAccount.getAccountNumber());
			System.out.println("Current Balance: "+ closingAccount.getBalance());
			
            System.out.print("Please make sure that you want to close this account(y/n) : ");
            String confirm = scanner.nextLine();
            if(confirm.toLowerCase().equals("y")) {
            	accountsList.remove(closingAccount);
            	customerList.remove(closingAccount.customer);
            	System.out.println("Account Closed!");
            }
            else {
            	System.out.println("Account Closing cancelled");
            }
		}else {
			System.out.println("Account does not exist");
		}
	}
	
    private static void loginToAccount() {                               // Login to account function 
        System.out.println("### LOGIN TO ACCOUNT ###");
        System.out.print("Enter Your account Number : ");
        scanner.nextLine(); 
        String acc_num = scanner.nextLine();
        Account account = isAccount(acc_num);
        if (account != null) {
            System.out.println("Login successful!");
            accountOperations(account);
        } else {
            System.out.println("Invalid Account Number!");
        }
    }
    private static void accountOperations(Account account) {                // Functions to do operations on account
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n=== ACCOUNT OPERATIONS ===");
            System.out.println("Account: " + account.getAccountNumber() + " (" + account.customer.getName() + ")");
            System.out.println("1. Check Balance");
            System.out.println("2. Make Deposit");
            System.out.println("3. Make Withdrawal");
            System.out.println("4. Transfer Amount");
            System.out.println("5. Print Account Statement");
            System.out.println("6. Calculate Zakat");
            System.out.println("7. Display Deductions");
            if (account instanceof SavingsAccount) {                         // checking is the account is savings
                System.out.println("8. Calculate Interest");
            }
            System.out.println("9. Logout");
            System.out.print("Enter the option : ");
            
            int choice = getInt();
            
            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = getDouble(); 
                    account.makeDeposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = getDouble(); 
                    account.makeWithdrawal(withdrawAmount);
                    break;
                case 4:
                    transferAmount(account);
                    break;
                case 5:
                    account.printStatement();
                    break;
                case 6:
                    account.calculateZakat();
                    break;
                case 7:
                    account.displayAllDeductions();
                    break;
                case 8:
                    if (account instanceof SavingsAccount) {                                   // checking is the account is savings
                        ((SavingsAccount) account).calculateInterest();
                    } else {
                        System.out.println("Interest calculation is only available for Savings accounts.");
                    }
                    break;
                case 9:
                    System.out.println("Logged out!");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
    
    private static void transferAmount(Account fromAccount) {                     // Function to make the transaction to transfer amount
        System.out.print("Enter beneficiary account number: ");
        scanner.nextLine(); 
        String beneficiaryAccountNumber = scanner.nextLine();
        Account toAccount = isAccount(beneficiaryAccountNumber);
        if (toAccount != null) {
            System.out.print("Enter the amount that you wanna transfer: ");
            double amount = getDouble();
            fromAccount.transferAmount(toAccount, amount);
        } else {
            System.out.println("Beneficiary account not found!");
        }
    }
    
    private static void setInterestRate() {                                // Function to Set interest rate if you want to 
        System.out.println("### SET INTEREST RATE ###");
        System.out.print("Enter new interest rate (percentage): ");
        double newRate = getDouble();
        int savingsAccountCount = 0;
        for (Account account : accountsList) {
            if (account instanceof SavingsAccount) {
                ((SavingsAccount) account).setInterestRate(newRate);
                savingsAccountCount++;
            }
        }
        System.out.println("Interest rate updated to " + newRate + "% for " + savingsAccountCount + " savings accounts.");
    }

    private static void displayAllAccounts() {
        System.out.println("### ALL ACCOUNT DETAILS ###");
        if (accountsList.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        
        for (Account account : accountsList) {
            account.printStatement();
        }
    }
    
    private static void displayAllDeductions() {
        System.out.println("### ALL ACCOUNT DEDUCTIONS ###");
        if (accountsList.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        for (Account account : accountsList) {
            System.out.println("\n" + "=".repeat(50));
            account.displayAllDeductions();
        }
    }
    
	private static int getInt() {
	    while(!scanner.hasNextInt()) {
	    	System.out.print("Invalid Number, please enter a valid number: ");
	    	scanner.next();
	    }
	    return scanner.nextInt();
	}
	
	private static double getDouble() {
	    while(!scanner.hasNextDouble()) {
	    	System.out.print("Invalid Number, please enter a valid number: ");
	    	scanner.next();
	    }
	    return scanner.nextDouble();
	}
	
	private static Account isAccount(String an) {
		for(Account a : accountsList) {
			if(a.getAccountNumber().equals(an)) {
				return a;
			}
		}
		return null;
	}

	public static void main(String[] args) {
		System.out.println("#### WELCOME TO NEERAJ'S ACCOUNT MANAGEMENT SYSTEM ####");

		boolean program = true;
		while(program) {
			displayMainMenu();
			int choice = getInt();
			
			switch(choice) {
				case 1:
					openNewAccount();
					break;
				case 2:
					closeAccount();
					break;
				case 3:
					loginToAccount();
					break;
				case 4:
					setInterestRate();
					break;
				case 5:
					displayAllAccounts();
					break;
				case 6:
					displayAllDeductions();
					break;
				case 7:
					System.out.println("Thank you for using Neeraj's Account Management System!");
					program = false;
					break;
				default:
					System.out.println("Invalid choice! Please try again.");
			}
		}
		scanner.close();
	}
}