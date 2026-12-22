# BankingSystem

A console-based bank account management system built in Java, demonstrating core Object-Oriented Programming (OOP) principles:

- **Inheritance & Polymorphism:** Specialized account types (such as SavingsAccount) extending a base Account class.
- **Encapsulation:** Controlled access to account balances and transaction operations.
- **Custom Exceptions:** Dedicated error handling with InsufficientFundsException.
- **Collections:** Managing multiple accounts within Bank.

## Project Structure

- src/Main.java – Application entry point and console menu.
- src/Bank.java – Manages the collection of bank accounts and operations.
- src/Account.java – Base class defining core account attributes and behaviors.
- src/SavingsAccount.java – Subclass extending Account with savings-specific features.
- src/Exceptions/InsufficientFundsException.java – Custom exception for invalid withdrawal amounts.
