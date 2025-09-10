

---

# Account Management System

A **console-based Account Management System** developed in **Java**.
This system enables users to create and manage different types of bank accounts, including **Savings Accounts** and **Checking Accounts**. It supports essential banking operations such as deposits, withdrawals, transfers, account statements, as well as account-type–specific features like **interest calculation**, **Zakat deductions**, and **transaction fees**.

---

## ✨ Features

* **Account Management**

  * Open a new Savings or Checking account
  * Close existing accounts
  * Login to an account for transactions

* **Account Operations**

  * Check balance
  * Deposit funds
  * Withdraw funds
  * Transfer money between accounts
  * Print a detailed account statement
  * **Savings Account only**: Interest calculation and Zakat deductions
  * **Checking Account only**: Overdraft support and transaction fee tracking

* **Administrative Tools**

  * View all accounts
  * View all deductions (Zakat and fees)
  * Update the interest rate for all savings accounts

---

## 🚀 Getting Started

### Prerequisites

* Install **Java Development Kit (JDK 8 or higher)**

### Running the Application

1. Clone the repository to your local machine
2. Compile the Java files
3. Run the main class to launch the system

---

## 🖥️ Sample Usage Flow

1. **Open a new account**

   * Select whether to create a Savings or Checking account
   * Provide customer details (name, address, phone)
   * The system assigns a unique account number

2. **Login to account**

   * Enter the account number to access account operations

3. **Perform operations**

   * Deposit, withdraw, transfer funds, or check balance
   * Print transaction history for detailed account activity

4. **Special account functions**

   * Savings Account: Interest calculation and Zakat deductions
   * Checking Account: Overdraft handling and transaction fees

5. **Administrative access**

   * Display all accounts
   * Display all deductions applied
   * Update the interest rate for savings accounts

---

## 🏗️ System Design Overview

The project follows an **Object-Oriented Programming (OOP)** approach with well-structured classes:

* **Main**: Controls the program flow and provides menu options
* **Customer**: Stores personal details and is linked to an account
* **Account (Abstract)**: Defines common banking operations (deposit, transfer, balance check, statements)
* **SavingsAccount**: Extends `Account` with interest calculation and Zakat features
* **CheckingAccount**: Extends `Account` with overdraft and transaction fee handling
* **Transaction**: Stores details of each transaction, including type, amount, and timestamp

---
