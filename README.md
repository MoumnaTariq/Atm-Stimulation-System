# 💳 ATM Simulation System

A simple Java program that simulates an **ATM machine** with login, deposit, withdraw, and balance check features.  
The system validates user input and uses loops for security and menu navigation.

---

## ✨ Features
- **PIN Authentication**  
  - Predefined PIN = `1234`  
  - User has **3 attempts** (using a `for` loop)  
  - Locked after 3 wrong attempts  

- **ATM Menu** (using `while` loop)  
  1. Deposit  
  2. Withdraw  
  3. Check Balance  
  4. Exit  

- **Methods Implemented**  
  - `deposit(int amount)` → increases balance if amount > 0  
  - `withdraw(int amount)` → decreases balance if enough funds  
  - `checkBalance()` → prints current balance  

- **Input Validation**  
  - No negative deposits/withdrawals  
  - `continue` used for invalid options  
  - `break` used to exit  

---

## 🛠️ How to Run
1. Clone or download this repository.
2. Open the project in any Java IDE (NetBeans, IntelliJ, Eclipse) or use terminal.
3. Compile the program:
   ```bash
   javac ATMSystem.java
