# Account Management System

This is a console-based Account Management System developed in Java. It allows users to open, close, and manage different types of bank accounts, including checking and savings accounts. The system handles various banking operations like deposits, withdrawals, transfers, and includes specific features for each account type, such as interest calculation and Zakat deductions for savings accounts, and transaction fees for checking accounts.

## Features

  - **Open New Account**: Create either a **Savings Account** or a **Checking Account**.
  - **Close Account**: Permanently close an existing account.
  - **Login to Account**: Access your account to perform transactions.
  - **Account Operations**:
      - Check balance
      - Make deposits
      - Make withdrawals
      - Transfer funds to another account
      - Print a detailed account statement
      - Calculate Zakat (for Savings Accounts)
      - Calculate Interest (for Savings Accounts)
  - **Administrative Functions**:
      - Display all accounts
      - Display all deductions (Zakat and transaction fees)
      - Set a new interest rate for all savings accounts

## Getting Started

### Prerequisites

  - Java Development Kit (JDK) 8 or higher installed on your machine.

### How to Run

1.  **Clone the repository**:

    ```bash
    git clone <repository-url>
    ```

2.  **Compile the Java files**:
    Navigate to the project directory and compile all the `.java` files.

    ```bash
    cd Account_Management_System
    javac *.java
    ```

3.  **Run the application**:
    Execute the `Main` class to start the program.

    ```bash
    java Account_Management_System.Main
    ```

## Class Diagram

The system is built with a clear object-oriented structure. The core classes are:

  - `Main`: The entry point of the application. It contains the main menu and handles user input and navigation.
  - `Customer`: Represents a customer with personal details like name, address, and phone number.
  - `Account` (abstract class): The base class for all account types. It defines common behaviors such as making deposits, checking balances, and transferring amounts. It also includes abstract methods for operations specific to sub-classes like `makeWithdrawal` and `calculateZakat`.
  - `CheckingAccount`: A sub-class of `Account`. It includes features like an overdraft limit and charges a transaction fee after a certain number of free transactions.
  - `SavingsAccount`: A sub-class of `Account`. It supports interest calculation and Zakat deductions based on the account balance.
  - `Transaction`: Represents a single transaction with details like amount, type (e.g., deposit, withdrawal), and a timestamp.

<!-- end list -->

```mermaid
classDiagram
    class Main {
        -ArrayList<Account> accountsList
        -ArrayList<Customer> customerList
        -Scanner scanner
        -int startingAccountNumber
        +main()
        -displayMainMenu()
        -openNewAccount()
        -closeAccount()
        -loginToAccount()
        -accountOperations()
        -transferAmount()
        -setInterestRate()
        -displayAllAccounts()
        -displayAllDeductions()
    }
    class Customer {
        -String Name
        -String Address
        -String Phone_Number
        -Account account
        +Customer(name, address, PN, Acc)
        +setName()
        +getAddress()
        +getPhoneNumber()
        +printCustomerDetails()
    }
    abstract class Account {
        #String accountNumber
        #double accountBalance
        #LocalDateTime accountOpeningTime
        #ArrayList<Transaction> transactionList
        #Customer customer
        +Account(accountNumber, C)
        +setAccountNumber()
        +getBalance()
        +getAccountNumber()
        +makeDeposit(amount)
        +checkBalance()
        +printStatement()
        +transferAmount(beneficiary, amount)
        +abstract makeWithdrawal(amount)
        +abstract canWithdraw(amount)
        +abstract displayAllDeductions()
        +abstract calculateZakat()
    }
    class CheckingAccount {
        -static double overDraftLimit
        -static double transactionFee
        -static double numberOfFreeTransactions
        -int transaction_count
        -double totaLTransactionFees
        -ArrayList<String> deductionList
        +CheckingAccount(AccNum, C)
        +canWithdraw(amount)
        +makeDeposit(amount)
        +makeWithdrawal(amount)
        +calculateZakat()
        +displayAllDeductions()
    }
    class SavingsAccount {
        -double interestRate
        -double totalZakat
        -ArrayList<String> zakatDeductionList
        +SavingsAccount(accountNumber, C)
        +setInterestRate(newRate)
        +getInterestRate()
        +calculateInterest()
        +canWithdraw(amount)
        +makeWithdrawal(amount)
        +calculateZakat()
        +displayAllDeductions()
    }
    class Transaction {
        #double transactionAmount
        #String transactionType
        #LocalDateTime transactionTime
        +Transaction(amount, t_type)
        +getTransactionTime()
        +getTransactionAmount()
        +getTransactionType()
    }

    Main "1" *-- "many" Account
    Main "1" *-- "many" Customer
    Account "1" -- "1" Customer
    Account "1" *-- "many" Transaction
    Account <|-- CheckingAccount
    Account <|-- SavingsAccount
```
