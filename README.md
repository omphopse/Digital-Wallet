# Digital Wallet System - Console Application

A complete Console-Based Digital Wallet System similar to Paytm/PhonePe, built with Core Java and MySQL.

## Project Features

### User Features
- ✓ User Registration
- ✓ User Login with Role-Based Access
- ✓ Add Money to Wallet
- ✓ Send Money to Other Users
- ✓ Mobile Recharge
- ✓ View Transaction History
- ✓ Check Wallet Balance
- ✓ View Last 5 Transactions
- ✓ Logout

### Admin Features
- ✓ View All Users
- ✓ View Total Wallet Balance in System
- ✓ View All Transactions
- ✓ Search User by Mobile Number
- ✓ Logout

## Project Structure

```
Digital Wallet/
├── src/
│   ├── model/
│   │   ├── User.java              # User model class
│   │   └── Transaction.java       # Transaction model class
│   ├── dao/
│   │   ├── DBConnection.java      # JDBC database connection
│   │   ├── UserDAO.java           # User database operations
│   │   └── TransactionDAO.java    # Transaction database operations
│   ├── service/
│   │   └── WalletService.java     # Business logic layer
│   └── main/
│       └── DigitalWalletApp.java  # Main application & UI
└── database/
    └── schema.sql                 # MySQL database schema
```

## Technical Stack

- **Language:** Java (Core Java)
- **Database:** MySQL
- **JDBC Version:** MySQL Connector/J
- **Architecture:** Layered Architecture (Model-View-DAO-Service)

## Prerequisites

### System Requirements
- JDK 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J driver (mysql-connector-java-x.x.x.jar)

### Installation Steps

#### 1. Install MySQL
- Download and install MySQL from [mysql.com](https://www.mysql.com/)
- Start MySQL Server

#### 2. Download MySQL Connector/J
- Download from [MySQL Website](https://dev.mysql.com/downloads/connector/j/)
- Extract and copy `mysql-connector-java-x.x.x.jar` to your project lib folder

#### 3. Create Database
Execute the SQL script in MySQL:

```bash
mysql -u root -p < database/schema.sql
```

Or manually:
1. Open MySQL Workbench or Command Line
2. Copy and paste contents of `database/schema.sql`
3. Execute the script

### Initial Admin Credentials
- **Mobile:** 9999999999
- **Password:** admin123

### Sample User Credentials
- **Mobile:** 9876543210 / **Password:** john123
- **Mobile:** 9876543211 / **Password:** jane123
- **Mobile:** 9876543212 / **Password:** bob123

## Compilation & Execution

### Windows

#### 1. Compile the Project
```bash
cd "Digital Wallet"
javac -d bin -cp "lib/mysql-connector-java-x.x.x.jar" src/model/*.java src/dao/*.java src/service/*.java src/main/*.java
```

#### 2. Run the Application
```bash
java -cp "bin;lib/mysql-connector-java-x.x.x.jar" main.DigitalWalletApp
```

### Linux/Mac

#### 1. Compile the Project
```bash
cd "Digital Wallet"
javac -d bin -cp "lib/mysql-connector-java-x.x.x.jar" src/model/*.java src/dao/*.java src/service/*.java src/main/*.java
```

#### 2. Run the Application
```bash
java -cp "bin:lib/mysql-connector-java-x.x.x.jar" main.DigitalWalletApp
```

## Database Configuration

Edit `src/dao/DBConnection.java` if your MySQL configuration is different:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/digital_wallet";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = ""; // Your MySQL password
```

## Database Schema

### Users Table
| Field | Type | Constraints |
|-------|------|-------------|
| user_id | INT | AUTO_INCREMENT PRIMARY KEY |
| full_name | VARCHAR(100) | NOT NULL |
| mobile_number | VARCHAR(15) | UNIQUE NOT NULL |
| email | VARCHAR(100) | NOT NULL |
| password | VARCHAR(100) | NOT NULL (Plain text) |
| wallet_balance | DOUBLE | DEFAULT 0 |
| role | VARCHAR(10) | DEFAULT 'USER' |

### Transactions Table
| Field | Type | Constraints |
|-------|------|-------------|
| txn_id | INT | AUTO_INCREMENT PRIMARY KEY |
| sender_mobile | VARCHAR(15) | NOT NULL, FOREIGN KEY |
| receiver_mobile | VARCHAR(15) | NOT NULL, FOREIGN KEY |
| amount | DOUBLE | NOT NULL |
| txn_type | VARCHAR(30) | NOT NULL (ADD_MONEY, SEND_MONEY, RECHARGE) |
| txn_date | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP |

## Application Flow

### User Registration
```
1. Select Register from Main Menu
2. Enter Full Name, Mobile (10 digits), Email, Password
3. Confirm Password
4. Account created successfully
```

### User Login
```
1. Select Login from Main Menu
2. Enter Mobile Number and Password
3. Role-based menu displayed
   - USER: User menu
   - ADMIN: Admin menu
```

### Add Money
```
User Menu → Add Money to Wallet → Enter Amount
Transaction recorded automatically
```

### Send Money
```
User Menu → Send Money → Enter Receiver's Mobile → Enter Amount
Validation:
- Cannot send to yourself
- Receiver must exist
- Sufficient balance required
```

### Mobile Recharge
```
User Menu → Recharge Mobile → Enter Amount (₹10-₹10000)
Balance updated automatically
```

## Key Features Implemented

### Security & Validation
- ✓ PreparedStatement for SQL Injection Prevention
- ✓ Mobile number format validation (10 digits)
- ✓ Email format validation
- ✓ Password confirmation
- ✓ Balance validation before transactions
- ✓ Duplicate mobile registration prevention

### User Experience
- ✓ Clean and organized console interface
- ✓ Formatted table display for transactions
- ✓ Clear success/error messages
- ✓ Input validation with helpful error messages
- ✓ Role-based menu system

### Data Integrity
- ✓ Proper exception handling
- ✓ Database connection management
- ✓ Transaction atomicity
- ✓ Automatic timestamp for transactions
- ✓ Foreign key constraints

## Usage Examples

### Register New User
```
=== USER REGISTRATION ===
Enter Full Name: Raj Kumar
Enter Mobile Number (10 digits): 9898989898
Enter Email: raj@email.com
Enter Password: raj@123
Confirm Password: raj@123
✓ Registration successful!
```

### Login and Send Money
```
=== USER LOGIN ===
Enter Mobile Number: 9876543210
Enter Password: john123
✓ Login successful!
Welcome, John Doe!

1. Send Money to Another User
Enter receiver's mobile number: 9876543211
Enter amount to send (₹): 500
✓ Successfully sent ₹500 to Jane Smith!
```

### Admin View All Users
```
=== ALL USERS ===
User ID | Full Name | Mobile | Email | Balance | Role
1 | John Doe | 9876543210 | john@email.com | 4500 | USER
2 | Jane Smith | 9876543211 | jane@email.com | 10500 | USER
```

## Troubleshooting

### Error: "MySQL JDBC Driver not found"
- Solution: Add `mysql-connector-java-x.x.x.jar` to classpath

### Error: "Database connection failed"
- Check MySQL Server is running
- Verify database name, username, and password
- Ensure digital_wallet database is created

### Error: "Duplicate entry for mobile_number"
- Mobile number must be unique
- Use different mobile number for registration

## Future Enhancements

- Password hashing with BCrypt or SHA-256
- Transaction history filtering by date
- Multi-language support
- GUI using Swing/JavaFX
- Email notifications
- Two-factor authentication
- Bill payment integration
- Data export to PDF/Excel

## Author Notes

This is a college project demonstrating:
- Object-Oriented Programming (OOP) principles
- Layered Architecture pattern
- JDBC and database connectivity
- Exception handling
- Input validation
- Data persistence

## License

This project is open source and available for educational purposes.

## Support

For issues or questions, refer to:
- Code comments in respective classes
- Database schema in `database/schema.sql`
- Sample test data in schema.sql

---

**Created:** 2026
**Project Type:** College Project - Console Application
**Language:** Java (Core Java)
