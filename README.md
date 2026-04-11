# Banking Management System 🏦

## 📖 Short Description
The **Banking Management System** is a robust, console-based Java application designed to simulate real-world banking operations. It leverages JDBC to interact securely with a backend **MS SQL Server** database. The project demonstrates secure data management and reliable financial transactions, utilizing SQL transaction handling (Commit and Rollback) to ensure the database remains consistent even if an operation fails midway.

## 🌟 Features
* **User Authentication:** Secure login and registration for bank customers.
* **Account Creation:** Seamlessly open new bank accounts.
* **Banking Operations:** Perform daily transactions securely, including deposits and withdrawals.
* **Fund Transfers:** Transfer money securely between different accounts.
* **Balance Inquiries:** Check current account balances at any time.
* **Transaction Handling:** Implements ACID properties using SQL commit and rollback features to ensure data integrity.

## 🛠️ Tech Stack
* **Programming Language:** Java
* **Database:** MS SQL Server
* **Database Connectivity:** JDBC (Java Database Connectivity)

## 📁 Project Structure
The repository is organized as follows:

```text
Banking_System/
├── .vscode/               # Contains Visual Studio Code specific settings and configurations.
├── lib/                   # Stores external dependencies (e.g., MS SQL Server JDBC driver .jar).
├── out/                   # Destination folder for compiled Java classes (.class files).
├── scripts/               # Contains SQL scripts used to create the database schema and tables.
├── src/                   # Main source code directory.
│   └── com/bankingmanagementsystem/  # Java source files (.java) containing the application logic.
└── README.md              # Project documentation.
