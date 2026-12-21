# Bank Management System (Java)

**Student:** Irfan Bin Kabir Iram  
**Student ID:** 252-35-339  
**Batch:** 45  
**Section:** C1  
**Course:** Object Oriented Programming Lab (`SE217`)  
**Course Teacher:** Tahmina Meem (Lecturer)  
**Semester:** Fall 2026  
**University:** Daffodil International University (DIU)

A desktop **Bank Management System** developed in Java (both **Java Swing GUI** and **Console-based menu**) in **Eclipse IDE** for the OOP Lab Final Project.

## Features

| Feature | Description |
|---|---|
| Dashboard | View total number of accounts and combined balance (GUI) |
| Create Account | Create a new account with account number, holder name, and initial deposit |
| Deposit Money | Deposit money into an existing account with balance validation |
| Withdraw Money | Withdraw money with insufficient balance validation |
| Accounts | Display all available account records and balances |
| Transaction History | Review account opening, deposit, and withdrawal records |

## How the Code is Organized

```text
BankManagementSystem/
├── .project
├── .classpath
├── src/
│   └── bankmanagement/
│       ├── Account.java                 # Account data and deposit/withdraw validation
│       ├── Bank.java                    # Stores accounts and finds accounts by number
│       ├── BankManagementSystem.java    # Java Swing graphical user interface (GUI)
│       └── Main.java                    # Console-based menu demonstration
├── docs/
│   └── screenshots/                     # Actual Eclipse IDE & execution screenshots
└── README.md
```

## Run in Eclipse IDE

1. Open **Eclipse IDE for Java Developers**.
2. Select **File → Import → General → Existing Projects into Workspace**.
3. Choose **Select root directory**, browse to the extracted `BankManagementSystem` folder, and click **Finish**.
4. In Package Explorer, expand `BankManagementSystem → src → bankmanagement`.
5. To run the **GUI application**, open `BankManagementSystem.java` → right-click → **Run As → Java Application**.
6. To run the **Console application**, open `Main.java` → right-click → **Run As → Java Application**.

## Screenshots (Captured from Eclipse IDE)

### 1. Eclipse Package Explorer
![Eclipse Project Explorer](docs/screenshots/01-eclipse-project-explorer.png)

### 2. Main.java Source Code
![Main.java Editor](docs/screenshots/02-main-java-editor.png)

### 3. Console Main Menu
![Console Main Menu](docs/screenshots/03-console-main-menu.png)

### 4. Create New Account
![Create Account](docs/screenshots/04-create-account.png)

### 5. Deposit Money
![Deposit Money](docs/screenshots/05-deposit-money.png)

### 6. Withdraw Money
![Withdraw Money](docs/screenshots/08-withdraw-money.png)

### 7. Display All Accounts
![Display All Accounts](docs/screenshots/06-display-all-accounts.png)

### 8. Transaction History
![Transaction History](docs/screenshots/07-transaction-history.png)

## OOP Concepts Demonstrated

- **Classes and Objects:** `Account`, `Bank`, `BankManagementSystem`, and `Main`.
- **Encapsulation:** Account fields are private and accessed through public methods.
- **Constructors:** Initialize account objects with validation.
- **Methods & Collections:** `ArrayList` stores account and transaction records.
- **Exception Handling:** Validates invalid amounts, duplicate accounts, and insufficient balance.
- **Java Swing Event Handling:** Tabs, buttons, forms, and tables respond to user actions.

## GitHub Repository
https://github.com/252-35-339-pixel/bank-management-system-java

## Notes
This is an educational demonstration project. Account data is stored in memory and cleared when the application closes.
