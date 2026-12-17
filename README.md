# Banking Management System (ATM Simulator)

A console-based Banking Management System developed using **Core Java**. This project simulates basic banking operations through separate Admin and Customer interfaces. It allows administrators to manage customer accounts and enables customers to perform transactions such as deposits, withdrawals, balance inquiries, and money transfers.

The project demonstrates the practical implementation of Object-Oriented Programming (OOP) concepts, Java Collections, exception handling, and modular programming.

## 1. Project Overview

The Banking Management System is a menu-driven Java application designed to simulate basic banking functionality.

The application provides two types of users:

- **Admin:** Responsible for creating, viewing, searching, and closing customer accounts.
- **Customer:** Can access their individual bank account and perform basic banking operations.

Each customer has a unique account number and a four-digit PIN for authentication. Multiple customer accounts are managed using Java's `HashMap` collection.

The application runs entirely in the console and does not require any external frameworks, databases, or third-party libraries.

## 2. Features

### Admin Module

The Admin module provides administrative control over customer accounts.

- **Admin Authentication:** Secure access to the admin menu using predefined credentials.
- **Create Customer Account:** Create new accounts by entering the customer's name, PIN, and initial deposit.
- **View All Accounts:** Display the details of all registered customer accounts.
- **Search Account:** Retrieve account details using an account number.
- **Close Account:** Close an existing account, provided its balance is zero.
- **Logout:** Return to the main menu.

### Customer Module

The Customer module allows individual customers to access their banking services.

- **Customer Authentication:** Login using an account number and PIN.
- **Check Balance:** View the current available account balance.
- **Deposit Money:** Add money to the customer's account.
- **Withdraw Money:** Withdraw money subject to available balance.
- **Transfer Money:** Transfer money to another registered customer account.
- **Transaction History:** View the customer's previous deposits, withdrawals, and transfers.
- **Account Details:** View personal account information.
- **Logout:** Exit the customer dashboard and return to the main menu.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Collections | Managing multiple accounts and transactions |
| HashMap | Storing customer accounts |
| ArrayList | Maintaining transaction history |
| Scanner | Reading console input |
| LocalDateTime | Recording transaction timestamps |
| DateTimeFormatter | Formatting transaction dates |
| Exception Handling | Handling invalid numerical input |
| Git & GitHub | Version control and project hosting |

**No external frameworks or libraries are used.**

## 4. Project Structure

```text
Banking-Management-System/
│
├── src/
│   ├── Main.java
│   ├── Admin.java
│   ├── Bank.java
│   ├── Account.java
│   ├── Transaction.java
│   └── BankOperations.java
│
├── .gitignore
└── README.md
```

### Class Responsibilities

**1. Main.java**

The entry point of the application.

- Contains the `main()` method.
- Displays the main menu.
- Handles Admin and Customer login.
- Manages the Admin and Customer dashboards.
- Accepts user input and directs operations to the appropriate classes.

**2. Admin.java**

Handles administrative functionalities.

- Validates admin login credentials.
- Creates customer accounts.
- Displays all registered accounts.
- Searches for customer accounts.
- Closes eligible accounts.

**3. Bank.java**

Manages multiple customer accounts.

- Stores accounts using a `HashMap`.
- Generates unique account numbers.
- Retrieves accounts using account numbers.
- Handles account deletion.
- Provides access to all registered accounts.

**4. Account.java**

Represents an individual customer's bank account.

- Stores account number, customer name, PIN, and balance.
- Uses encapsulation with private instance variables.
- Provides getter methods.
- Validates customer PINs.
- Handles balance updates through deposit and withdrawal methods.
- Maintains individual transaction history using an `ArrayList`.

**5. Transaction.java**

Represents an individual banking transaction.

- Stores transaction type.
- Stores transaction amount.
- Maintains a transaction description.
- Records the date and time of the transaction.
- Displays transaction details.

**6. BankOperations.java**

Contains the main banking operation logic.

- Handles deposits.
- Handles withdrawals.
- Processes money transfers between accounts.
- Displays account balances.
- Displays transaction history.

## 5. How the Application Works

### Step 1: Application Startup

When the application starts, the user is presented with the main menu:

```text
=================================
   WELCOME TO JAVA BANK
=================================

1. Admin Login
2. Customer Login
3. Exit

Enter your choice:
```

### Step 2: Admin Login

The administrator logs in using predefined credentials.

**Default Admin Credentials:**

```text
Username: admin
Password: admin123
```

After successful authentication, the Admin Dashboard is displayed.

### Step 3: Customer Account Creation

The administrator can create a customer account by entering:

- Customer name
- Four-digit PIN
- Initial deposit

The system automatically generates a unique account number.

Example:

```text
Account created successfully!

----- ACCOUNT DETAILS -----

Account Number : 100001
Customer Name  : Adi
Balance        : Rs. 4000.00
```

The newly created account is stored in the Bank class using a HashMap.

### Step 4: Customer Login

The customer can log in using the generated account number and PIN.

Only customers with valid account credentials can access their respective dashboards.

### Step 5: Banking Operations

After successful login, customers can:

- Check their current balance.
- Deposit money.
- Withdraw money.
- Transfer money to another registered account.
- View their transaction history.
- View their account details.

The account balance is updated whenever a valid transaction is performed.

### Step 6: Logout

Both Admin and Customer users can log out of their respective dashboards.

After logout, the application returns to the main menu, allowing another user to log in without restarting the application.

## 6. Data Management

The application uses Java Collections to manage banking information.

**HashMap**

The Bank class uses a HashMap to store multiple customer accounts.

```java
Map<Long, Account> accounts = new HashMap<>();
```

- Account number acts as the key.
- Account object acts as the value.
- Each account can be retrieved using its unique account number.

**ArrayList**

Each Account object maintains its own transaction history.

```java
List<Transaction> transactions = new ArrayList<>();
```

Whenever a deposit, withdrawal, or transfer occurs, a corresponding transaction record is added to the customer's transaction list.

**Note:** This version stores information in memory only. Customer accounts and transaction histories are not permanently saved. All data is reset when the application is terminated.

## 7. Object-Oriented Programming Concepts Used

This project demonstrates the following Java concepts:

| Concept | Implementation |
|---|---|
| Classes and Objects | Separate classes for accounts, transactions, admin, and banking operations |
| Encapsulation | Private account attributes with controlled access through methods |
| Constructors | Initializing Account, Admin, and Transaction objects |
| Abstraction | Separating banking operations from account management |
| Collections Framework | Using HashMap and ArrayList |
| Methods | Organizing application functionality into reusable methods |
| Exception Handling | Handling invalid numerical input using try-catch |
| Control Statements | Using loops, if-else conditions, and switch statements |

## 8. Installation and Setup

### Prerequisites

Before running the project, ensure that you have:

- Java Development Kit (JDK) installed.
- Visual Studio Code, Eclipse, or any Java-compatible IDE.
- Git (optional, for cloning the repository).

### Step 1: Clone the Repository

Open your terminal and execute:

```bash
git clone https://github.com/Adishree16/ATM-Simulator.git
```

### Step 2: Navigate to the Project Directory

```bash
cd ATM-Simulator
```

### Step 3: Compile the Java Files

Compile all Java source files using:

```bash
javac -d out src/*.java
```

This command compiles all Java files inside the `src` directory and places the generated `.class` files inside the `out` directory.

### Step 4: Run the Application

Execute the following command:

```bash
java -cp out Main
```

The application will start and display the main menu in the console.

## 9. Sample Test Scenario

The following scenario can be used to test the application.

| Operation | Customer | Amount |
|---|---|---:|
| Initial Deposit | Adi | ₹4,000 |
| Deposit | Adi | ₹2,000 |
| Withdrawal | Adi | ₹1,000 |
| Transfer to another customer | Adi | ₹500 |

Expected balance after these transactions:

```text
Initial Balance : Rs. 4000.00
Deposit         : Rs. 2000.00
Withdrawal      : Rs. 1000.00
Transfer        : Rs.  500.00
--------------------------------
Final Balance   : Rs. 4500.00
```

## 10. Current Limitations

This is a beginner-level console-based project developed for learning and demonstrating Core Java concepts.

Some limitations of the current implementation include:

- Account information is stored in memory and is not retained after application termination.
- Admin credentials are predefined in the source code.
- Customer PINs are stored as plain text.
- The application does not use a database.
- It does not provide a graphical user interface.
- It is not intended for real-world banking or financial transactions.

## 11. Future Enhancements

Possible improvements for future versions include:

- File handling for persistent data storage.
- Database integration using JDBC and MySQL.
- Improved authentication and PIN security.
- Enhanced transaction validation.
- A graphical user interface.

## 12. Learning Outcomes

Through this project, I gained practical experience in:

- Designing a multi-class Java application.
- Applying Object-Oriented Programming principles.
- Managing multiple objects using Java Collections.
- Implementing basic authentication.
- Handling financial transactions and balance updates.
- Maintaining transaction records.
- Using Git and GitHub for version control.

---

**Developed By:** Adishree

**Project Type:** Java Mini Project

**Programming Language:** Core Java

**Repository:** https://github.com/Adishree16/ATM-Simulator
