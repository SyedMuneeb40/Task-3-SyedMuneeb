# 🏦 ATM Simulation System

A robust, console-based ATM Simulation System built using Java.  
This project demonstrates the practical application of Object-Oriented Programming (OOP) principles such as:

- Encapsulation
- Abstraction
- Polymorphism

to simulate real-world banking operations.

---

# 📑 Table of Contents

- Key Features
- System Architecture
- Technologies Used
- How to Run
- Usage Instructions
- Testing Accounts
- Contributing

---

# ✨ Key Features

## 🔐 Secure Authentication
Validates user IBAN and Password before allowing any transaction.

---

## 💰 Core Banking Operations

### Deposit
Add funds to a specific account.

### Withdrawal
Deduct funds with built-in checks for:

- User balance
- ATM cash availability

### Balance Inquiry
Real-time check of current account holdings.

---

## ✅ Input Validation
Keypad logic ensures IBANs follow a specific format:

```text
42101-xxxxxx-x
```

---

## 🔄 Session Control
Users can type:

```text
ESC
```

at any input prompt to cancel the transaction and return to the home screen.

---

## 🧩 Modular Design
Separates hardware simulation:

- CardReader
- CashDispenser

from business logic:

- Transaction

---

# 🏗 System Architecture

The project is structured into several modules to ensure clean code and maintainability.

| Class / Interface | Description |
|---|---|
| `Atm.java` | Main entry point containing menu logic |
| `BankDatabase.java` | In-memory database storing accounts |
| `BankAccount.java` | Represents user account details |
| `Transaction.java` | Handles financial operations |
| `TransactionHandling.java` | Interface for transaction methods |
| `Keypad.java` | Handles user input and validation |
| `CardReader.java` | Simulates account identification |

---

# 🚀 Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| HashMap | Account data storage |
| OOP | Project architecture |
| Interfaces | Abstraction and modularity |

---

# 🛠 How to Run

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/atm-simulation-java.git
```

---

## 2️⃣ Navigate to Project Directory

```bash
cd atm-simulation-java
```

---

## 3️⃣ Compile the Code

```bash
javac com/project_3/*.java
```

---

## 4️⃣ Run the Application

```bash
java com.project_3.Atm
```

---

# 📋 Usage Instructions

When the program starts, select an option from the menu:

```text
1) DEPOSIT
2) WITHDRAW
3) CHECK BALANCE
4) EXIT
```

---

## 💳 IBAN Format

You must enter a valid IBAN starting with:

```text
42101
```

Example:

```text
42101-123456-7
```

---

## 🔒 Security

Enter your account password when prompted.

---

## ❌ Cancellation

To cancel any operation and return to the main menu:

```text
Type ESC
```

during IBAN or Password input.

---

# 🔑 Testing Accounts

Use these pre-loaded accounts for testing.

| IBAN | Password | Initial Balance |
|---|---|---|
| `42101-123456-7` | `google123` | 500,000.00 |
| `42101-234567-8` | `apple456` | 250,000.00 |
| `42101-567890-1` | `meta654` | 980,000.00 |

---

# 🤝 Contributing

Contributions are welcome!

Possible improvements:

- GUI Integration
- MySQL Database
- Transaction History
- Admin Panel
- Encryption

Feel free to fork the repository and submit a pull request.

---

# 👨‍💻 Author

**[Syed Muneeb Ahmed]**  
Java Developer & Software Enthusiast