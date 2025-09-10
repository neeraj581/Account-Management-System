Perfect 👍 Adding a **Sample Usage Flow** will make your README much more practical and beginner-friendly. Here’s the updated version with that section included:

---

# Account Management System

A **console-based Account Management System** developed in **Java**.
This system allows users to **open, close, and manage bank accounts** (both **Savings** and **Checking** accounts). It supports essential banking operations such as **deposits, withdrawals, transfers, account statements**, and account-type–specific features like **interest calculation**, **Zakat deductions**, and **transaction fees**.

---

## ✨ Features

* **Account Management**

  * Open a new **Savings** or **Checking** account
  * Close existing accounts
  * Login to an account for transactions

* **Account Operations**

  * Check balance
  * Deposit funds
  * Withdraw funds
  * Transfer money between accounts
  * Print a detailed account statement
  * **Savings Account only**:

    * Calculate Zakat
    * Calculate Interest

* **Administrative Tools**

  * View all accounts
  * View all deductions (Zakat & fees)
  * Update the global interest rate for savings accounts

---

## 🚀 Getting Started

### Prerequisites

* Java Development Kit (**JDK 8 or higher**) installed

### Running the Application

1. **Clone the repository**:

   ```bash
   git clone <repository-url>
   ```

2. **Compile the Java files**:

   ```bash
   cd Account_Management_System
   javac *.java
   ```

3. **Run the program**:

   ```bash
   java Account_Management_System.Main
   ```

---

## 🖥️ Sample Usage Flow

Here’s how a typical session looks:

1. **Open a new account**

   * Choose whether to create a **Savings** or **Checking** account
   * Enter customer details (name, address, phone)
   * The system generates a unique account number

2. **Login to your account**

   * Enter your account number to access account operations

3. **Perform operations**

   * **Deposit**: Add funds to your account
   * **Withdraw**: Take money out (checking overdraft/withdrawal rules)
   * **Transfer**: Send funds to another account by entering its number
   * **Check balance**: View your current balance
   * **Print statement**: Get a list of all transactions with timestamps

4. **Savings account extras**

   * Calculate **interest** based on the set interest rate
   * Deduct **Zakat** if applicable

5. **Checking account extras**

   * Track free transactions
   * Apply transaction fees after the free limit is exceeded

6. **Admin options**

   * View all accounts and balances
   * Review all deductions (Zakat and fees)
   * Update the interest rate for all savings accounts

---

## 🏗️ System Design

The project follows an **Object-Oriented Programming (OOP)** approach with clearly defined classes:

* **Main**: Entry point of the program, handles menus and user navigation
* **Customer**: Stores personal details (name, address, phone number)
* **Account** *(abstract)*: Base class for common account behaviors (deposit, balance check, transfers, statement)
* **CheckingAccount**: Inherits from `Account`, supports overdraft, transaction fees, and deductions
* **SavingsAccount**: Inherits from `Account`, supports interest calculation and Zakat deductions
* **Transaction**: Represents individual transactions with amount, type, and timestamp

---

## 📊 Class Diagram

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
        -String name
        -String address
        -String phoneNumber
        -Account account
        +Customer(name, address, phone, account)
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
        +Account(accountNumber, customer)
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
        -static double freeTransactions
        -int transactionCount
        -double totalTransactionFees
        -ArrayList<String> deductionList
        +CheckingAccount(accountNumber, customer)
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
        +SavingsAccount(accountNumber, customer)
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
        +Transaction(amount, type)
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

---
