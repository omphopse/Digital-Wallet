# Digital Wallet System - Code Architecture & Design

## Architecture Overview

This application follows a **3-Tier Layered Architecture**:

```
┌─────────────────────────────────────────────────┐
│           PRESENTATION LAYER (UI)               │
│       DigitalWalletApp.java (Main Class)        │
│    - Menu Display, User Input, Output Display   │
└──────────────────┬──────────────────────────────┘
                   │ Uses
                   ↓
┌─────────────────────────────────────────────────┐
│         BUSINESS LOGIC LAYER (Service)          │
│          WalletService.java                     │
│    - All Business Rules & Operations            │
└──────────────────┬──────────────────────────────┘
                   │ Uses
                   ↓
┌─────────────────────────────────────────────────┐
│         DATA ACCESS LAYER (DAO)                 │
│   UserDAO, TransactionDAO, DBConnection         │
│    - Database Operations & Queries              │
└──────────────────┬──────────────────────────────┘
                   │ Uses
                   ↓
┌─────────────────────────────────────────────────┐
│         DATA LAYER (Model)                      │
│    User.java, Transaction.java                  │
│  - Entity Classes & Data Structures             │
└─────────────────────────────────────────────────┘
                   │
                   ↓
            MySQL Database
         (digital_wallet)
```

---

## Class Descriptions & Responsibilities

### 1. Model Layer

#### **User.java** 
**Purpose:** Entity class representing a user

**Key Attributes:**
```java
- user_id: int                    (Primary Key)
- full_name: String
- mobile_number: String           (Unique Identifier)
- email: String
- password: String                (Plain text storage)
- wallet_balance: double          (Current balance)
- role: String                    (USER / ADMIN)
```

**Key Methods:**
- Constructors (with/without ID)
- Getters/Setters for all attributes
- toString() - For display

**Responsibilities:**
- Hold user data in memory
- Provide data encapsulation
- Serialization for display

---

#### **Transaction.java**
**Purpose:** Entity class representing a transaction

**Key Attributes:**
```java
- txn_id: int                     (Primary Key)
- sender_mobile: String
- receiver_mobile: String
- amount: double
- txn_type: String                (ADD_MONEY, SEND_MONEY, RECHARGE)
- txn_date: LocalDateTime         (Timestamp)
```

**Key Methods:**
- Constructors (with/without ID and timestamp)
- Getters/Setters
- toString() - Formatted transaction display

**Responsibilities:**
- Store transaction details
- Format transaction for display
- Track transaction timeline

---

### 2. Data Access Layer (DAO)

#### **DBConnection.java**
**Purpose:** Centralized database connection management

**Key Methods:**
```java
- getConnection()                 Returns active DB connection
- closeConnection(Connection)     Safely close connection
- testConnection()                Verify DB connectivity
```

**Key Features:**
- Static initialization of MySQL driver
- Singleton-like connection handling
- Exception handling for connection failures

**Database Configuration (Edit if needed):**
```java
DB_URL = "jdbc:mysql://localhost:3306/digital_wallet"
DB_USER = "root"
DB_PASSWORD = ""              // Add your MySQL password
```

**Connection Flow:**
```
getConnection()
    ↓
DriverManager.getConnection(DB_URL, USER, PASSWORD)
    ↓
Return Connection or null (if failed)
```

---

#### **UserDAO.java**
**Purpose:** All user-related database operations

**Key Methods:**

1. **registerUser(User user)** → boolean
   - Check if mobile already exists
   - INSERT new user record
   - Handle duplicate key errors

2. **loginUser(String mobile, String password)** → User
   - SELECT user by mobile and password
   - Return User object if match found
   - Return null if not found

3. **getUserByMobile(String mobile)** → User
   - SELECT user by mobile number
   - Used internally for all lookups

4. **getAllUsers()** → List<User>
   - SELECT all users (Admin feature)
   - Return list of all users

5. **updateWalletBalance(String mobile, double newBalance)** → boolean
   - UPDATE wallet_balance for user
   - Called after add money, send money, recharge

6. **isMobileExists(String mobile)** → boolean
   - Check if mobile number registered
   - Used for validation

7. **getTotalWalletBalance()** → double
   - SELECT SUM(wallet_balance)
   - Admin feature

**SQL Queries Used:**
```sql
-- Insert User
INSERT INTO users (full_name, mobile_number, email, password, 
                   wallet_balance, role) VALUES (?, ?, ?, ?, ?, ?)

-- Login
SELECT * FROM users WHERE mobile_number = ? AND password = ?

-- Update Balance
UPDATE users SET wallet_balance = ? WHERE mobile_number = ?

-- Get Total Balance
SELECT SUM(wallet_balance) as total FROM users
```

**Error Handling:**
- Duplicate entry: "Mobile number already registered!"
- Other errors: Display error message

---

#### **TransactionDAO.java**
**Purpose:** All transaction-related database operations

**Key Methods:**

1. **insertTransaction(Transaction txn)** → boolean
   - INSERT new transaction record
   - Called after every wallet operation

2. **getAllTransactions()** → List<Transaction>
   - SELECT all transactions (Admin feature)
   - Ordered by date DESC

3. **getTransactionHistory(String mobile)** → List<Transaction>
   - SELECT transactions WHERE sender or receiver = mobile
   - User's complete transaction history

4. **getLastTransactions(String mobile, int limit)** → List<Transaction>
   - SELECT last N transactions
   - Used for "Last 5 Transactions" feature

**SQL Queries Used:**
```sql
-- Insert Transaction
INSERT INTO transactions (sender_mobile, receiver_mobile, amount, txn_type) 
VALUES (?, ?, ?, ?)

-- Get All Transactions
SELECT * FROM transactions ORDER BY txn_date DESC

-- Get User Transactions
SELECT * FROM transactions 
WHERE sender_mobile = ? OR receiver_mobile = ? 
ORDER BY txn_date DESC
```

**Data Mapping:**
- SQL TIMESTAMP → LocalDateTime conversion
- Handles null timestamps gracefully

---

### 3. Business Logic Layer (Service)

#### **WalletService.java**
**Purpose:** All business rules and application logic

**Constructor:**
```java
public WalletService() {
    userDAO = new UserDAO();
    transactionDAO = new TransactionDAO();
}
```

**Key Methods - User Operations:**

1. **registerUser(String fullName, String mobile, String email, 
                  String password, String role)** → boolean
   - Validates all inputs
   - Checks for duplicate mobile
   - Creates User object
   - Calls UserDAO.registerUser()

2. **loginUser(String mobile, String password)** → User
   - Validates inputs
   - Calls UserDAO.loginUser()
   - Returns User object or null

**Key Methods - Wallet Operations:**

3. **addMoneyToWallet(String mobile, double amount)** → boolean
   ```
   - Validate amount > 0
   - Get user from DB
   - newBalance = currentBalance + amount
   - Update balance in DB
   - Insert transaction record
   ```

4. **sendMoneyToUser(String senderM, String receiverM, double amount)** → boolean
   ```
   - Validate amount > 0
   - Check sender != receiver
   - Get sender and receiver details
   - Check sender has sufficient balance
   - senderBalance -= amount
   - receiverBalance += amount
   - Update both in DB
   - Insert transaction record
   ```

5. **rechargeMobile(String mobile, double amount)** → boolean
   ```
   - Validate ₹10 ≤ amount ≤ ₹10000
   - Get user details
   - Check balance >= amount
   - newBalance = balance - amount
   - Update in DB
   - Insert transaction record
   ```

**Key Methods - Query Operations:**

6. **getWalletBalance(String mobile)** → double
   - Returns current balance

7. **getTransactionHistory(String mobile)** → List<Transaction>
   - Returns all transactions

8. **getLastTransactions(String mobile, int limit)** → List<Transaction>
   - Returns last N transactions

**Admin Methods:**

9. **getAllUsers()** → List<User>
   - Calls UserDAO.getAllUsers()

10. **getAllTransactions()** → List<Transaction>
    - Calls TransactionDAO.getAllTransactions()

11. **searchUserByMobile(String mobile)** → User
    - Calls UserDAO.getUserByMobile()

12. **getTotalWalletBalance()** → double
    - Calls UserDAO.getTotalWalletBalance()

**Validation Logic in Service:**
```
registerUser()
├─ fullName not empty
├─ email not empty
├─ password not empty
├─ email contains @
├─ mobile not already registered
└─ Create new User if valid

addMoneyToWallet()
├─ amount > 0
├─ user exists
└─ Update balance if valid

sendMoneyToUser()
├─ amount > 0
├─ sender != receiver
├─ sender exists
├─ receiver exists
├─ sender has sufficient balance
└─ Update both if valid

rechargeMobile()
├─ amount >= 10
├─ amount <= 10000
├─ user exists
├─ user has sufficient balance
└─ Update balance if valid
```

---

### 4. Presentation Layer (UI)

#### **DigitalWalletApp.java**
**Purpose:** Main application entry point and user interface

**Main Components:**

1. **main(String[] args)**
   - Entry point
   - Initialize WalletService and Scanner
   - Display welcome screen
   - Run main menu loop

2. **Display Methods:**
   - displayWelcome()         - Startup banner
   - displayMainMenu()        - Login/Register options
   - displayUserMenu()        - User options
   - displayAdminMenu()       - Admin options

3. **User Operations:**
   - registerUser()           - Registration UI
   - loginUser()             - Login UI
   - userMenu()              - User menu loop
   - adminMenu()             - Admin menu loop

4. **User Features:**
   - addMoneyMenu()          - Add money UI
   - sendMoneyMenu()         - Send money UI
   - rechargeMenu()          - Mobile recharge UI
   - viewTransactionHistory() - Transaction table
   - checkBalance()          - Display balance
   - viewLastTransactions()  - Last 5 transactions

5. **Admin Features:**
   - viewAllUsers()          - Users table (admin)
   - viewTotalBalance()      - System balance (admin)
   - viewAllTransactions()   - All transactions (admin)
   - searchUser()            - User search (admin)

6. **Utility Methods:**
   - getIntInput()           - Parse integer from user
   - getDoubleInput()        - Parse double from user
   - isValidMobile()         - Validate mobile format
   - repeatChar()            - Create separator lines
   - centerText()            - Center text for display

**Menu Flow:**

```
START
  ↓
Welcome Screen
  ↓
Main Menu (Register/Login/Exit)
  ├─ Register
  │   ├─ Get details
  │   └─ Return to Main Menu
  ├─ Login
  │   ├─ Role == ADMIN?
  │   │   ├─ YES → Admin Menu
  │   │   │ ├─ View Users
  │   │   │ ├─ View Balance
  │   │   │ ├─ View Transactions
  │   │   │ ├─ Search User
  │   │   │ └─ Logout
  │   │   └─ NO → User Menu
  │   │     ├─ Add Money
  │   │     ├─ Send Money
  │   │     ├─ Recharge
  │   │     ├─ View History
  │   │     ├─ Check Balance
  │   │     ├─ Last 5 Txn
  │   │     └─ Logout
  └─ Exit
      ↓
     END
```

**UI Features:**
- Clean table formatting
- Formatted output (₹ symbol)
- Success/Error messages
- Input validation with feedback
- Separator lines for clarity
- Centered titles

**Exception Handling:**
- Invalid input numbers
- NumberFormatException handling
- Graceful error messages

---

## Data Flow Examples

### Example 1: Send Money Flow

```
User Input
    ↓
DigitalWalletApp.sendMoneyMenu()
    ├─ Get receiver mobile & amount
    ├─ Call WalletService.sendMoneyToUser(sender, receiver, amount)
    │   ↓
    │   WalletService validates inputs
    │   ├─ amount > 0?
    │   ├─ sender != receiver?
    │   ├─ UserDAO.getUserByMobile(sender)
    │   ├─ UserDAO.getUserByMobile(receiver)
    │   ├─ Check balance
    │   ├─ UserDAO.updateWalletBalance(sender, newSenderBalance)
    │   ├─ UserDAO.updateWalletBalance(receiver, newReceiverBalance)
    │   ├─ TransactionDAO.insertTransaction()
    │   └─ Return true/false
    ├─ Display success/error message
    └─ Return to user menu
```

### Example 2: Transaction History Flow

```
User Input (View Transaction History)
    ↓
DigitalWalletApp.viewTransactionHistory()
    ├─ Get user mobile from loggedInUser
    ├─ Call WalletService.getTransactionHistory(mobile)
    │   ↓
    │   TransactionDAO.getTransactionHistory(mobile)
    │   ├─ Connect to DB (DBConnection.getConnection())
    │   ├─ Execute SELECT query
    │   ├─ Parse ResultSet to List<Transaction>
    │   └─ Return list
    ├─ Format and display as table
    │   ├─ Header row
    │   ├─ Data rows
    │   └─ Footer row
    └─ Return to user menu
```

### Example 3: Admin View All Users Flow

```
Admin Menu (View All Users)
    ↓
DigitalWalletApp.viewAllUsers()
    ├─ Call WalletService.getAllUsers()
    │   ↓
    │   UserDAO.getAllUsers()
    │   ├─ Connect to DB
    │   ├─ Execute SELECT * FROM users
    │   ├─ Parse all records
    │   └─ Return List<User>
    ├─ Display formatted table
    │   ├─ Column headers
    │   ├─ User rows
    │   └─ Total count
    └─ Return to admin menu
```

---

## Database Schema Relationships

```
┌─────────────────────────┐
│       USERS             │
├─────────────────────────┤
│ user_id (PK)            │
│ full_name               │
│ mobile_number (UNIQUE)  │◄───────────┐
│ email                   │            │ FK
│ password                │            │ Relationship
│ wallet_balance          │            │
│ role                    │            │
└─────────────────────────┘            │
                                       │
                                       │
┌─────────────────────────┐            │
│    TRANSACTIONS         │            │
├─────────────────────────┤            │
│ txn_id (PK)             │            │
│ sender_mobile (FK)      │◄───────────┤
│ receiver_mobile (FK)    │◄───────────┤
│ amount                  │            │
│ txn_type                │            │
│ txn_date                │            │
└─────────────────────────┘            │
                                       │
                    Both reference mobile_number
```

---

## Key Design Patterns Used

1. **DAO Pattern (Data Access Object)**
   - Separates data access logic from business logic
   - Each DAO handles specific entity operations

2. **Service Locator Pattern**
   - WalletService provides access to all DAOs
   - Single point for business logic

3. **MVC-like Pattern**
   - Model: User.java, Transaction.java
   - View: DigitalWalletApp.java (UI)
   - Controller: WalletService.java (Logic)

4. **Singleton-like Pattern**
   - DBConnection provides centralized connection

5. **Factory Pattern (implicit)**
   - WalletService creates DAO objects

---

## Security Considerations

⚠️ **Note:** This is a college project. For production use, implement:

1. **Password Hashing**
   - Use BCrypt or Argon2
   - Never store plain text passwords

2. **SQL Injection Prevention**
   - ✓ Already using PreparedStatement
   - Prevents malicious SQL injection

3. **Authentication**
   - Add session tokens
   - Implement timeout
   - Add login attempt limits

4. **Authorization**
   - Already implemented role-based access
   - Verify role before operations

5. **Input Validation**
   - ✓ Mobile format validated
   - ✓ Email format validated
   - ✓ Amount validation

6. **Audit Logging**
   - Track all operations
   - Log admin actions
   - Maintain audit trail

---

## Performance Considerations

1. **Database Indexing**
   - Mobile number indexed (used in queries)
   - Transaction date indexed (for sorting)

2. **Connection Pooling**
   - Currently creates new connection per query
   - Should use HikariCP or Apache DBCP for production

3. **Query Optimization**
   - Using proper WHERE clauses
   - Using LIMIT for pagination

4. **Memory Usage**
   - Large result sets loaded into memory
   - Should implement pagination for large data

---

## Testing Strategy

1. **Unit Testing** (Can be added)
   - Test each DAO method
   - Test service methods
   - Test validation logic

2. **Integration Testing**
   - Test full workflows
   - Test data persistence
   - Test transaction atomicity

3. **User Acceptance Testing**
   - Manual testing of all features
   - Refer to TESTING.md

---

## Code Quality Features

✓ **Proper Exception Handling**
- Try-catch blocks for SQLException
- Try-finally for resource cleanup
- Meaningful error messages

✓ **Code Organization**
- Layered architecture
- Clear separation of concerns
- Consistent naming conventions

✓ **Documentation**
- JavaDoc comments
- Inline comments for complex logic
- Method descriptions

✓ **Resource Management**
- Automatic connection closing
- Prepared statement cleanup
- Result set handling

---

## Future Enhancement Opportunities

1. **Features**
   - Bill payment integration
   - Loan/Credit system
   - Investment features
   - Cashback rewards

2. **Technical**
   - Switch to ORM (Hibernate/JPA)
   - Add REST API
   - Implement transaction management
   - Add encryption

3. **UI/UX**
   - Migrate to GUI (Swing/JavaFX)
   - Mobile app version
   - Web interface
   - Dark mode

4. **Infrastructure**
   - Connection pooling
   - Caching layer
   - Message queues
   - Microservices

---

## References

- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- MySQL Documentation: https://dev.mysql.com/doc/
- Design Patterns: https://refactoring.guru/design-patterns
- Best Practices: https://www.oracle.com/java/technologies/

---

This architecture ensures:
- **Scalability:** Easy to add new features
- **Maintainability:** Clear code organization
- **Testability:** All components can be tested independently
- **Reusability:** Components can be used in other projects
