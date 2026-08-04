# ATM Interface (Java)

A console-based ATM Interface developed in Java as part of the **Oasis Infobyte Java Development Internship**.

This project demonstrates Object-Oriented Programming (OOP) concepts including classes, objects, encapsulation, constructors, ArrayList, and menu-driven programming.

---

## Features

- User Login using User ID and PIN
- Maximum 3 Login Attempts
- Deposit Money
- Withdraw Money
- Transfer Money Between Accounts
- Balance Inquiry
- Transaction History
- Exit Application
- Stores transaction history using ArrayList
- Object-Oriented Design with multiple classes

---

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- VS Code
- Java Collections (ArrayList)

---

## Project Structure

```
ATMInterface/
│
├── src/
│   ├── Main.java
│   ├── ATM.java
│   ├── Bank.java
│   ├── Account.java
│   └── Transaction.java
│
├── screenshots/
│
├── README.md
└── .gitignore
```

---

## Sample Login Credentials

| User ID | PIN | Account Holder |
|---------|-----|----------------|
| 1001 | 1234 | Sai Preetham |
| 1002 | 5678 | Rahul Sharma |
| 1003 | 4321 | Priya Reddy |

---

## How to Run

### Compile

```bash
javac src/*.java
```

### Run

```bash
java -cp src Main
```

Or simply open the project in **Visual Studio Code** and click the **Run** button.

---

## Functionalities

### Login

- User enters User ID and PIN
- Maximum 3 attempts
- Invalid login is handled properly

### Deposit

- Deposit money into the account
- Balance updates automatically

### Withdraw

- Checks available balance
- Displays "Insufficient Balance" if funds are not enough

### Transfer

- Transfer money to another account
- Updates both sender and receiver balances

### Balance Inquiry

- Displays current account balance

### Transaction History

- Displays all deposits, withdrawals, and transfers with date and time

---

## OOP Concepts Used

- Classes and Objects
- Constructors
- Encapsulation
- ArrayList
- Method Calling
- Object Interaction

---

## Future Enhancements

- Database (MySQL/SQLite) Integration
- Graphical User Interface (Java Swing)
- Password Encryption
- Admin Dashboard
- Receipt Generation
- Account Registration

---

## Screenshots

## Screenshots

### Login Screen

![Login](screenshots/login.png)

### Main Menu

![Menu](screenshots/menu.png)

### Deposit

![Deposit](screenshots/deposit.png)

### Withdraw

![Withdraw](screenshots/withdraw.png)


### Balance Inquiry

![Balance](screenshots/balance.png)

### Transaction History

![History](screenshots/history.png)

### exit History

![History](screenshots/exit.png)

---

## Author

**Sai Preetham Madasu**

Java Development Intern

---

