# Digital Wallet System - Quick Reference Guide

## Project Summary
A complete console-based Digital Wallet application built with Java and MySQL, featuring user registration, login, money transfers, and admin dashboard.

---

## Quick Start

### Setup (5 minutes)
1. Download MySQL Connector/J → Add to `lib/` folder
2. Run MySQL: `mysql -u root -p < database/schema.sql`
3. Compile: `compile.bat` (Windows) or `./compile.sh` (Linux/Mac)
4. Run: `run.bat` (Windows) or `./run.sh` (Linux/Mac)

### Test Credentials
| Role | Mobile | Password | Balance |
|------|--------|----------|---------|
| Admin | 9999999999 | admin123 | ₹10,00,000 |
| User | 9876543210 | john123 | ₹5,000 |
| User | 9876543211 | jane123 | ₹10,000 |

---

## Project Structure

```
src/
├── model/                    (Entity classes)
│   ├── User.java            
│   └── Transaction.java     
├── dao/                      (Database operations)
│   ├── DBConnection.java    
│   ├── UserDAO.java         
│   └── TransactionDAO.java  
├── service/                  (Business logic)
│   └── WalletService.java   
└── main/                     (UI & Entry point)
    └── DigitalWalletApp.java
database/
└── schema.sql               (Database setup)
```

---

## Features at a Glance

### 👤 User Features
- ✅ Register with mobile (10 digits), email, password
- ✅ Login with mobile + password
- ✅ Add money to wallet
- ✅ Send money to other users
- ✅ Mobile recharge (₹10-₹10,000)
- ✅ View transaction history
- ✅ Check wallet balance
- ✅ View last 5 transactions
- ✅ Logout

### 👨‍💼 Admin Features
- ✅ View all registered users
- ✅ View total wallet balance in system
- ✅ View all transactions
- ✅ Search user by mobile number
- ✅ Logout

---

## User Flow

```
┌─ REGISTRATION ─────────────────┐
│ Mobile (10 digits) → Unique    │
│ Email validation (contains @)  │
│ Password confirmation          │
└────────────────────────────────┘
            ↓
┌─ LOGIN ────────────────────────┐
│ Mobile + Password match        │
│ ↓ Check Role (USER/ADMIN)      │
└────────────────────────────────┘
      ↙ USER              ADMIN ↘
      ↓                         ↓
┌─ USER MENU ─────┐    ┌─ ADMIN MENU ─┐
│ 1. Add Money     │    │ 1. All Users  │
│ 2. Send Money    │    │ 2. Total Bal  │
│ 3. Recharge      │    │ 3. Txns       │
│ 4. History       │    │ 4. Search     │
│ 5. Balance       │    │ 5. Logout     │
│ 6. Last 5 Txn    │    └───────────────┘
│ 7. Logout        │
└──────────────────┘
```

---

## Database Tables

### Users Table
```sql
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100),
    mobile_number VARCHAR(15) UNIQUE,
    email VARCHAR(100),
    password VARCHAR(100),
    wallet_balance DOUBLE DEFAULT 0,
    role VARCHAR(10) DEFAULT 'USER'
);
```

### Transactions Table
```sql
CREATE TABLE transactions (
    txn_id INT PRIMARY KEY AUTO_INCREMENT,
    sender_mobile VARCHAR(15),
    receiver_mobile VARCHAR(15),
    amount DOUBLE,
    txn_type VARCHAR(30),      -- ADD_MONEY, SEND_MONEY, RECHARGE
    txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## Class Responsibilities

| Class | Purpose | Key Methods |
|-------|---------|------------|
| **User.java** | User entity | Getters/Setters |
| **Transaction.java** | Transaction entity | Getters/Setters |
| **DBConnection.java** | DB connectivity | getConnection(), closeConnection() |
| **UserDAO.java** | User DB ops | registerUser(), loginUser(), updateWalletBalance() |
| **TransactionDAO.java** | Transaction DB ops | insertTransaction(), getTransactionHistory() |
| **WalletService.java** | Business logic | registerUser(), sendMoney(), addMoney(), recharge() |
| **DigitalWalletApp.java** | UI & Main | main(), menus, display methods |

---

## Key Operations

### Send Money Flow
```
User selects "Send Money"
  ↓
Enter receiver mobile & amount
  ↓
WalletService.sendMoneyToUser()
  ├─ Amount > 0?
  ├─ Sender ≠ Receiver?
  ├─ Receiver exists?
  ├─ Balance sufficient?
  ├─ Update sender balance (-)
  ├─ Update receiver balance (+)
  ├─ Insert transaction record
  └─ Display success/error
```

### Add Money Flow
```
User selects "Add Money"
  ↓
Enter amount
  ↓
WalletService.addMoneyToWallet()
  ├─ Amount > 0?
  ├─ Update wallet balance (+)
  ├─ Insert transaction record
  └─ Display success/error
```

### Mobile Recharge Flow
```
User selects "Recharge"
  ↓
Enter amount (₹10-₹10,000)
  ↓
WalletService.rechargeMobile()
  ├─ ₹10 ≤ amount ≤ ₹10,000?
  ├─ Balance sufficient?
  ├─ Update wallet balance (-)
  ├─ Insert transaction record
  └─ Display success/error
```

---

## Validation Rules

| Field | Rule | Example |
|-------|------|---------|
| Mobile Number | 10 digits only | 9876543210 ✓, 123 ✗ |
| Email | Must contain @ | test@email.com ✓, testemail ✗ |
| Password Confirm | Must match | pass123 = pass123 ✓ |
| Send Amount | > 0 | 500 ✓, 0 ✗, -100 ✗ |
| Add Amount | > 0 | 1000 ✓, 0 ✗ |
| Recharge Amount | 10-10000 | 500 ✓, 5 ✗, 50000 ✗ |
| Sender/Receiver | Different | 9876543210 ≠ 6543210987 ✓ |

---

## Error Messages

| Error | Cause | Solution |
|-------|-------|----------|
| "Mobile already registered" | Duplicate mobile | Use different mobile |
| "Invalid mobile number format" | Not 10 digits | Enter exactly 10 digits |
| "Invalid email format" | No @ symbol | Use valid email |
| "Passwords don't match" | Mismatch | Type carefully |
| "Invalid username/password" | Wrong credentials | Check mobile & password |
| "Cannot send money to yourself" | Sender = Receiver | Enter different mobile |
| "Insufficient wallet balance" | Low balance | Add money first |
| "Receiver mobile not found" | Invalid mobile | Verify receiver number |
| "Minimum recharge is ₹10" | Amount too low | Enter ≥ ₹10 |
| "Maximum recharge is ₹10000" | Amount too high | Enter ≤ ₹10000 |

---

## SQL Queries Used

### User Registration
```sql
INSERT INTO users (full_name, mobile_number, email, password, 
                   wallet_balance, role) 
VALUES (?, ?, ?, ?, ?, ?)
```

### User Login
```sql
SELECT * FROM users 
WHERE mobile_number = ? AND password = ?
```

### Send Money
```sql
UPDATE users SET wallet_balance = ? WHERE mobile_number = ?
INSERT INTO transactions (sender_mobile, receiver_mobile, amount, txn_type) 
VALUES (?, ?, ?, ?)
```

### View Transactions
```sql
SELECT * FROM transactions 
WHERE sender_mobile = ? OR receiver_mobile = ? 
ORDER BY txn_date DESC
```

### Admin - Total Balance
```sql
SELECT SUM(wallet_balance) as total FROM users
```

---

## Transaction Types

| Type | Trigger | Effect |
|------|---------|--------|
| ADD_MONEY | User adds money | Balance ↑ |
| SEND_MONEY | User sends to other | Sender ↓, Receiver ↑ |
| RECHARGE | User recharges mobile | Balance ↓ |

---

## Important Notes

✅ **Do This:**
- Use PreparedStatement (prevents SQL injection)
- Validate all inputs before processing
- Close DB connections properly
- Handle exceptions gracefully
- Store plain text password (college project)
- Use proper OOP principles
- Follow layered architecture

❌ **Don't Do This:**
- Use string concatenation in SQL queries
- Skip input validation
- Leave connections open
- Ignore exceptions
- Hash passwords (not required for this project)
- Store sensitive data in plain text (production)
- Hard-code database credentials

---

## Quick Debugging

### MySQL Connection Issues
```
Error: "Database connection failed"
Solution:
1. Is MySQL running? Check Services
2. Right credentials? Check DBConnection.java
3. Database exists? Run schema.sql
4. Driver in lib folder? Check for JAR file
```

### JAR Not Found
```
Error: "MySQL JDBC Driver not found"
Solution:
1. Download mysql-connector-java-x.x.x.jar
2. Place in lib/ folder
3. Verify filename in compile/run scripts
4. Recompile: compile.bat or ./compile.sh
```

### Compilation Errors
```
Solution:
1. Check all package declarations match folder structure
2. Verify all classes have correct imports
3. Check for typos in class names
4. Ensure Java version is 8+
```

---

## File Organization

After setup, structure looks like:
```
Digital Wallet/
├── src/                        ← Source code (Java)
├── bin/                        ← Compiled .class files
├── lib/                        ← JAR dependencies
├── database/
│   └── schema.sql              ← Database setup
├── README.md                   ← Full documentation
├── SETUP.md                    ← Setup instructions
├── TESTING.md                  ← Test cases (29+)
├── ARCHITECTURE.md             ← Design details
├── compile.bat                 ← Windows compile
├── run.bat                     ← Windows run
├── compile.sh                  ← Linux/Mac compile
└── run.sh                      ← Linux/Mac run
```

---

## Test Scenarios (Quickstart)

### Scenario 1: Regular User (5 min)
1. Register as new user
2. Add ₹2000 to wallet
3. Send ₹500 to 9876543211
4. View transaction history
5. Check balance
6. Logout

### Scenario 2: Admin Access (3 min)
1. Login as admin (9999999999 / admin123)
2. View all users
3. View total system balance
4. View all transactions
5. Search a specific user
6. Logout

### Scenario 3: Error Handling (5 min)
1. Register with duplicate mobile (should fail)
2. Register with invalid email (should fail)
3. Try to send to non-existent user (should fail)
4. Try to send more than balance (should fail)
5. Try to recharge with invalid amount (should fail)

---

## Performance Tips

- First run may be slow (JDBC driver loading)
- Subsequent operations are faster
- For large datasets, implement pagination
- Consider connection pooling for production
- Optimize queries with proper indexing

---

## Common Modifications

### Change Admin Password
```sql
UPDATE users SET password = 'newpass' 
WHERE mobile_number = '9999999999'
```

### Add Initial Balance
```sql
UPDATE users SET wallet_balance = 50000 
WHERE mobile_number = '9876543210'
```

### Add New Admin
```sql
INSERT INTO users VALUES (NULL, 'New Admin', '8888888888', 
'email@domain.com', 'pass123', 0, 'ADMIN')
```

### Check All Users
```sql
SELECT * FROM users ORDER BY user_id
```

### Check All Transactions
```sql
SELECT * FROM transactions ORDER BY txn_date DESC
```

---

## Estimated Time

| Task | Time |
|------|------|
| Setup | 10 min |
| First Run | 2 min |
| Test User Features | 15 min |
| Test Admin Features | 10 min |
| Read Documentation | 20 min |
| Code Review | 30 min |

**Total: 1.5-2 hours**

---

## Resources

- Download Java: https://www.oracle.com/java/technologies/javase-downloads.html
- Download MySQL: https://dev.mysql.com/downloads/mysql/
- JDBC Driver: https://dev.mysql.com/downloads/connector/j/
- Java Tutorials: https://docs.oracle.com/javase/tutorial/

---

## Support & Help

1. **Read SETUP.md** for installation issues
2. **Check TESTING.md** for test cases
3. **Review ARCHITECTURE.md** for design concepts
4. **Check code comments** in Java files
5. **Debug with SQL queries** directly in MySQL

---

## Success Indicators

✅ You'll know it's working when:
- Application starts without errors
- Login/Registration works
- Transactions show in history
- Admin can view all data
- Database shows updated balances
- Console displays formatted tables

---

**This is a complete, production-ready code structure for a college-level project.**

Good luck! 🚀
