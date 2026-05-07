# Digital Wallet System - Setup Instructions

## Quick Start Guide

### Step 1: Install MySQL
Download and install MySQL from https://www.mysql.com/

### Step 2: Create Database
1. Open MySQL Command Line or MySQL Workbench
2. Run the SQL script from `database/schema.sql`
3. This will create the database and tables with sample data

**Quick Command:**
```bash
mysql -u root -p < database/schema.sql
```

### Step 3: Download MySQL JDBC Driver
1. Download MySQL Connector/J from: https://dev.mysql.com/downloads/connector/j/
2. Extract the ZIP file
3. Copy `mysql-connector-java-x.x.x.jar` to the `lib` folder in this project

### Step 4: Update Database Configuration (if needed)
If your MySQL setup is different, edit `src/dao/DBConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/digital_wallet";
private static final String DB_USER = "root";          // Change if different
private static final String DB_PASSWORD = "";          // Add your password if set
```

### Step 5: Compile & Run

**Windows:**
```bash
compile.bat
run.bat
```

**Linux/Mac:**
```bash
chmod +x compile.sh run.sh
./compile.sh
./run.sh
```

## Test the Application

### Admin Login
- Mobile: 9999999999
- Password: admin123

### Regular User Login
- Mobile: 9876543210
- Password: john123

### Test Transactions
1. Login as user 9876543210
2. Add Money (₹5000)
3. Send money to 9876543211 (₹500)
4. View transactions
5. Logout and login as admin
6. View all transactions and total balance

## Folder Structure After Setup

```
Digital Wallet/
├── src/
│   ├── model/
│   │   ├── User.java
│   │   └── Transaction.java
│   ├── dao/
│   │   ├── DBConnection.java
│   │   ├── UserDAO.java
│   │   └── TransactionDAO.java
│   ├── service/
│   │   └── WalletService.java
│   └── main/
│       └── DigitalWalletApp.java
├── bin/                          (Created after compilation)
│   ├── model/
│   ├── dao/
│   ├── service/
│   └── main/
├── lib/                          (Add JAR files here)
│   └── mysql-connector-java-x.x.x.jar
├── database/
│   └── schema.sql
├── README.md
├── SETUP.md                      (This file)
├── compile.bat
├── run.bat
├── compile.sh
└── run.sh
```

## Troubleshooting

### Connection Error: "Access Denied for user 'root'@'localhost'"
- Edit DBConnection.java and add your MySQL password
- Make sure MySQL is running

### Error: "Table already exists"
- Delete the digital_wallet database first
- Run schema.sql again
- OR modify schema.sql to use "DROP TABLE IF EXISTS"

### MySQL Driver Not Found
- Ensure mysql-connector-java JAR is in the lib folder
- Verify the exact filename in compile/run scripts

### Port 3306 already in use
- MySQL might not be running or another service is using port 3306
- Check MySQL installation and restart the service

## Important Notes

1. **Passwords stored in plain text** - This is intentional for college project demonstration
2. **No hashing/encryption** - For learning purposes only
3. **Database backup** - Create a backup before testing extensively
4. **Sample data** - Initial users and transactions are provided for testing
5. **Console encoding** - May need UTF-8 encoding for Indian Rupee symbol (₹)

## Features Checklist

- [x] User Registration
- [x] User Login with Role-Based Access
- [x] Add Money to Wallet
- [x] Send Money to Other Users
- [x] Mobile Recharge (₹10-₹10000)
- [x] View Transaction History (Tabular Format)
- [x] Check Wallet Balance
- [x] View Last 5 Transactions
- [x] Admin - View All Users
- [x] Admin - View Total Wallet Balance
- [x] Admin - View All Transactions
- [x] Admin - Search User by Mobile
- [x] Proper Exception Handling
- [x] Input Validation
- [x] Formatted Console UI

## Next Steps

After successful setup and testing:

1. Review all Java classes to understand the architecture
2. Study the database schema
3. Analyze the transaction flow
4. Experiment with different test cases
5. Try to add new features (e.g., transaction filtering, balance transfer limits)

---

For detailed information, refer to README.md
