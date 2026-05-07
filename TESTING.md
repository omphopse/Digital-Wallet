# Digital Wallet System - Testing & Use Cases

## Pre-requisites for Testing
1. MySQL Server is running
2. Database created with schema.sql
3. Application compiled and ready to run
4. All classes in correct packages

## Test Account Credentials

### Admin Account
```
Mobile:   9999999999
Password: admin123
Role:     ADMIN
Balance:  ₹1,000,000
```

### Regular Users
```
User 1:
Mobile:   9876543210
Password: john123
Balance:  ₹5,000

User 2:
Mobile:   9876543211
Password: jane123
Balance:  ₹10,000

User 3:
Mobile:   9876543212
Password: bob123
Balance:  ₹7,500
```

---

## Test Case 1: User Registration

**Test Case ID:** TC-001
**Title:** User Registration with Valid Data
**Steps:**
1. Run application
2. Select "1. Register"
3. Enter Full Name: "Arun Kumar"
4. Enter Mobile: "9988776655" (10 digits)
5. Enter Email: "arun@email.com"
6. Enter Password: "arun@123"
7. Confirm Password: "arun@123"

**Expected Result:** ✓ Registration successful message

---

## Test Case 2: User Registration - Duplicate Mobile

**Test Case ID:** TC-002
**Title:** Registration with Existing Mobile Number
**Steps:**
1. Run application
2. Select "1. Register"
3. Enter Full Name: "Test User"
4. Enter Mobile: "9876543210" (Already exists)
5. Enter Email: "test@email.com"
6. Enter Password: "test123"
7. Confirm Password: "test123"

**Expected Result:** ✗ "Mobile number already registered!"

---

## Test Case 3: User Registration - Password Mismatch

**Test Case ID:** TC-003
**Title:** Registration with Mismatched Passwords
**Steps:**
1. Run application
2. Select "1. Register"
3. Enter Full Name: "Test User"
4. Enter Mobile: "9111111111"
5. Enter Email: "test@email.com"
6. Enter Password: "pass123"
7. Confirm Password: "pass456"

**Expected Result:** ✗ "Passwords don't match!"

---

## Test Case 4: User Login - Valid Credentials

**Test Case ID:** TC-004
**Title:** Login with Correct Credentials
**Steps:**
1. Run application
2. Select "2. Login"
3. Enter Mobile: "9876543210"
4. Enter Password: "john123"

**Expected Result:** 
- ✓ Login successful message
- User Menu displayed

---

## Test Case 5: User Login - Invalid Credentials

**Test Case ID:** TC-005
**Title:** Login with Wrong Password
**Steps:**
1. Run application
2. Select "2. Login"
3. Enter Mobile: "9876543210"
4. Enter Password: "wrongpass"

**Expected Result:** ✗ "Invalid mobile number or password!"

---

## Test Case 6: Add Money to Wallet

**Test Case ID:** TC-006
**Title:** Add Money Successfully
**Setup:** Logged in as user 9876543210
**Steps:**
1. Select "1. Add Money to Wallet"
2. Enter amount: "1000"

**Expected Result:**
- ✓ Successfully added ₹1000 to your wallet!
- Check wallet balance should now show old balance + 1000

---

## Test Case 7: Add Money - Invalid Amount

**Test Case ID:** TC-007
**Title:** Add Money with Zero/Negative Amount
**Setup:** Logged in as user
**Steps:**
1. Select "1. Add Money to Wallet"
2. Enter amount: "-500"

**Expected Result:** ✗ "Amount must be greater than 0!"

---

## Test Case 8: Send Money - Valid Transaction

**Test Case ID:** TC-008
**Title:** Send Money to Another User
**Setup:** 
- Logged in as user 9876543210 (Balance: ₹5000)
- Receiver: 9876543211
**Steps:**
1. Select "2. Send Money to Another User"
2. Enter receiver mobile: "9876543211"
3. Enter amount: "500"

**Expected Result:**
- ✓ Successfully sent ₹500 to Jane Smith!
- Sender balance: 4500
- Receiver balance: 10500 (both updated in DB)

---

## Test Case 9: Send Money - To Self

**Test Case ID:** TC-009
**Title:** Attempt to Send Money to Self
**Setup:** Logged in as user
**Steps:**
1. Select "2. Send Money to Another User"
2. Enter receiver mobile: "9876543210" (Same as sender)
3. Enter amount: "100"

**Expected Result:** ✗ "Cannot send money to yourself!"

---

## Test Case 10: Send Money - Insufficient Balance

**Test Case ID:** TC-010
**Title:** Send Money with Insufficient Balance
**Setup:** 
- Logged in as user 9876543210 (Balance: ₹5000)
- Try to send ₹10000
**Steps:**
1. Select "2. Send Money to Another User"
2. Enter receiver mobile: "9876543211"
3. Enter amount: "10000"

**Expected Result:** 
- ✗ "Insufficient wallet balance!"
- "Available balance: ₹5000"

---

## Test Case 11: Send Money - Invalid Receiver

**Test Case ID:** TC-011
**Title:** Send Money to Non-existent User
**Setup:** Logged in as user
**Steps:**
1. Select "2. Send Money to Another User"
2. Enter receiver mobile: "1111111111"
3. Enter amount: "100"

**Expected Result:** ✗ "Receiver mobile number not found!"

---

## Test Case 12: Mobile Recharge - Valid

**Test Case ID:** TC-012
**Title:** Mobile Recharge with Valid Amount
**Setup:** Logged in as user 9876543210 (Balance: ₹5000)
**Steps:**
1. Select "3. Recharge Mobile"
2. Enter amount: "100"

**Expected Result:**
- ✓ Mobile recharged with ₹100!
- Balance updated to ₹4900

---

## Test Case 13: Mobile Recharge - Minimum Amount

**Test Case ID:** TC-013
**Title:** Recharge with Amount Below Minimum
**Setup:** Logged in as user
**Steps:**
1. Select "3. Recharge Mobile"
2. Enter amount: "5"

**Expected Result:** ✗ "Minimum recharge amount is ₹10!"

---

## Test Case 14: Mobile Recharge - Maximum Amount

**Test Case ID:** TC-014
**Title:** Recharge with Amount Above Maximum
**Setup:** Logged in as user
**Steps:**
1. Select "3. Recharge Mobile"
2. Enter amount: "15000"

**Expected Result:** ✗ "Maximum recharge amount is ₹10000!"

---

## Test Case 15: View Transaction History

**Test Case ID:** TC-015
**Title:** View All Transactions of User
**Setup:** Logged in as user 9876543210
**Steps:**
1. Select "4. View Transaction History"

**Expected Result:**
- Table displayed with columns:
  - Txn ID | Type | From | To | Amount | Date
- All transactions of user displayed

---

## Test Case 16: Check Wallet Balance

**Test Case ID:** TC-016
**Title:** Check Current Wallet Balance
**Setup:** Logged in as user
**Steps:**
1. Select "5. Check Wallet Balance"

**Expected Result:**
- Current Balance: ₹[Amount] displayed

---

## Test Case 17: View Last 5 Transactions

**Test Case ID:** TC-017
**Title:** View Last 5 Transactions
**Setup:** Logged in as user 9876543210
**Steps:**
1. Select "6. View Last 5 Transactions"

**Expected Result:**
- Maximum 5 transactions displayed
- In descending order (latest first)

---

## Test Case 18: Admin Login

**Test Case ID:** TC-018
**Title:** Admin Login
**Steps:**
1. Run application
2. Select "2. Login"
3. Enter Mobile: "9999999999"
4. Enter Password: "admin123"

**Expected Result:**
- ✓ Login successful
- ADMIN MENU displayed (different from User Menu)

---

## Test Case 19: Admin - View All Users

**Test Case ID:** TC-019
**Title:** View All Users (Admin Feature)
**Setup:** Logged in as admin
**Steps:**
1. Select "1. View All Users"

**Expected Result:**
- Table displayed with columns:
  - User ID | Full Name | Mobile | Email | Balance | Role
- All users listed

---

## Test Case 20: Admin - View Total Wallet Balance

**Test Case ID:** TC-020
**Title:** View Total Wallet Balance in System (Admin)
**Setup:** Logged in as admin
**Steps:**
1. Select "2. View Total Wallet Balance in System"

**Expected Result:**
- Total Wallet Balance in System: ₹[Sum of all balances] displayed

---

## Test Case 21: Admin - View All Transactions

**Test Case ID:** TC-021
**Title:** View All System Transactions (Admin)
**Setup:** Logged in as admin
**Steps:**
1. Select "3. View All Transactions"

**Expected Result:**
- Table displayed with all transactions in system
- Columns: Txn ID | Type | From | To | Amount | Date
- Total Transactions count shown

---

## Test Case 22: Admin - Search User by Mobile

**Test Case ID:** TC-022
**Title:** Search User by Mobile Number (Admin)
**Setup:** Logged in as admin
**Steps:**
1. Select "4. Search User by Mobile Number"
2. Enter mobile: "9876543210"

**Expected Result:**
- User details displayed:
  - User ID, Full Name, Mobile, Email, Balance, Role

---

## Test Case 23: Admin - Search User - Not Found

**Test Case ID:** TC-023
**Title:** Search Non-existent User (Admin)
**Setup:** Logged in as admin
**Steps:**
1. Select "4. Search User by Mobile Number"
2. Enter mobile: "1234567890"

**Expected Result:** ✗ "User not found!"

---

## Test Case 24: Logout

**Test Case ID:** TC-024
**Title:** User Logout
**Setup:** Logged in as user
**Steps:**
1. Select "7. Logout"

**Expected Result:**
- ✓ Logged out successfully!
- Main Menu displayed

---

## Test Case 25: Database Persistence

**Test Case ID:** TC-025
**Title:** Verify Data Persistence
**Setup:** 
- Perform multiple transactions
- Add new users
**Steps:**
1. Logout
2. Login again
3. Check wallet balance
4. View transaction history

**Expected Result:**
- All changes persist
- Data retrieved from database correctly

---

## Test Case 26: Input Validation - Invalid Mobile Format

**Test Case ID:** TC-026
**Title:** Registration with Invalid Mobile Format
**Setup:** On Registration screen
**Steps:**
1. Select "1. Register"
2. Enter Mobile: "123" (less than 10 digits)
3. Fill other fields

**Expected Result:** ✗ "Invalid mobile number!" and registration prevented

---

## Test Case 27: Input Validation - Invalid Email Format

**Test Case ID:** TC-027
**Title:** Registration with Invalid Email
**Setup:** On Registration screen
**Steps:**
1. Select "1. Register"
2. Enter Email: "invalidemail" (no @)
3. Fill other fields

**Expected Result:** ✗ "Invalid email format!" message

---

## Test Case 28: Input Validation - Empty Fields

**Test Case ID:** TC-028
**Title:** Registration with Empty Fields
**Setup:** On Registration screen
**Steps:**
1. Select "1. Register"
2. Enter Full Name: "" (empty)
3. Continue

**Expected Result:** ✗ "All fields are required!" message

---

## Test Case 29: Input Validation - Non-Numeric Amount

**Test Case ID:** TC-029
**Title:** Send Money with Non-Numeric Amount
**Setup:** Logged in as user
**Steps:**
1. Select "2. Send Money"
2. Enter receiver: "9876543211"
3. Enter amount: "abc" (non-numeric)

**Expected Result:** ✗ "Invalid input!" error message

---

## Performance Test Cases

### Test Case 30: Large Transaction History
**Test Case ID:** TC-030
- After 100+ transactions, view history
- **Expected:** All transactions load successfully

### Test Case 31: Multiple Concurrent Users
**Test Case ID:** TC-031
- Run multiple instances of application
- Perform transactions simultaneously
- **Expected:** No data corruption, consistency maintained

---

## Bug Report Format

If you find an issue, report it as:

```
Bug ID: [Date-Number]
Title: [Issue Title]
Severity: HIGH/MEDIUM/LOW
Steps to Reproduce:
1. [Step 1]
2. [Step 2]
Expected Result: [What should happen]
Actual Result: [What actually happened]
Screenshot: [If applicable]
```

---

## Quick Test Workflow

1. **Register New User** (TC-001)
2. **Login** as new user (TC-004)
3. **Add Money** (TC-006)
4. **Send Money** to existing user (TC-008)
5. **View Transactions** (TC-015)
6. **Logout** (TC-024)
7. **Login as Admin** (TC-018)
8. **View All Users** (TC-019)
9. **View All Transactions** (TC-021)
10. **Search User** (TC-022)

---

## Expected Test Completion Time
- Full test suite: 45-60 minutes
- Quick sanity check: 10-15 minutes

---

For any issues, verify:
1. MySQL is running
2. Database is correctly created
3. All JAR files are in classpath
4. Java version is 8 or higher
