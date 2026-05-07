package service;

import dao.UserDAO;
import dao.TransactionDAO;
import model.User;
import model.Transaction;
import java.util.List;

/**
 * Wallet Service Class
 * Contains business logic for all wallet operations
 */
public class WalletService {
    private UserDAO userDAO;
    private TransactionDAO transactionDAO;

    public WalletService() {
        this.userDAO = new UserDAO();
        this.transactionDAO = new TransactionDAO();
    }

    /**
     * Register new user
     * @param fullName User's full name
     * @param mobileNumber User's mobile number
     * @param email User's email
     * @param password User's password
     * @param role User's role (USER or ADMIN)
     * @return true if registration successful
     */
    public boolean registerUser(String fullName, String mobileNumber, String email, String password, String role) {
        // Check if mobile already exists
        if (userDAO.isMobileExists(mobileNumber)) {
            System.out.println("✗ Mobile number already registered!");
            return false;
        }

        // Validate inputs
        if (fullName.trim().isEmpty() || email.trim().isEmpty() || password.trim().isEmpty()) {
            System.out.println("✗ All fields are required!");
            return false;
        }

        if (!email.contains("@")) {
            System.out.println("✗ Invalid email format!");
            return false;
        }

        User user = new User(fullName, mobileNumber, email, password, role);
        return userDAO.registerUser(user);
    }

    /**
     * Login user
     * @param mobileNumber User's mobile number
     * @param password User's password
     * @return User object if login successful, null otherwise
     */
    public User loginUser(String mobileNumber, String password) {
        if (mobileNumber.trim().isEmpty() || password.trim().isEmpty()) {
            System.out.println("✗ Mobile number and password required!");
            return null;
        }
        return userDAO.loginUser(mobileNumber, password);
    }

    /**
     * Add money to wallet
     * @param mobileNumber User's mobile number
     * @param amount Amount to add
     * @return true if operation successful
     */
    public boolean addMoneyToWallet(String mobileNumber, double amount) {
        if (amount <= 0) {
            System.out.println("✗ Amount must be greater than 0!");
            return false;
        }

        User user = userDAO.getUserByMobile(mobileNumber);
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }

        double newBalance = user.getWalletBalance() + amount;
        
        // Update wallet balance
        if (userDAO.updateWalletBalance(mobileNumber, newBalance)) {
            // Insert transaction record
            Transaction transaction = new Transaction(mobileNumber, mobileNumber, amount, "ADD_MONEY");
            transactionDAO.insertTransaction(transaction);
            System.out.println("✓ Successfully added ₹" + amount + " to your wallet!");
            return true;
        }

        System.out.println("✗ Failed to add money to wallet!");
        return false;
    }

    /**
     * Send money to another user
     * @param senderMobile Sender's mobile number
     * @param receiverMobile Receiver's mobile number
     * @param amount Amount to send
     * @return true if operation successful
     */
    public boolean sendMoneyToUser(String senderMobile, String receiverMobile, double amount) {
        // Validate amount
        if (amount <= 0) {
            System.out.println("✗ Amount must be greater than 0!");
            return false;
        }

        // Check if sending to self
        if (senderMobile.equals(receiverMobile)) {
            System.out.println("✗ Cannot send money to yourself!");
            return false;
        }

        // Get sender details
        User sender = userDAO.getUserByMobile(senderMobile);
        if (sender == null) {
            System.out.println("✗ Sender not found!");
            return false;
        }

        // Check sender balance
        if (sender.getWalletBalance() < amount) {
            System.out.println("✗ Insufficient wallet balance!");
            System.out.println("  Available balance: ₹" + sender.getWalletBalance());
            return false;
        }

        // Get receiver details
        User receiver = userDAO.getUserByMobile(receiverMobile);
        if (receiver == null) {
            System.out.println("✗ Receiver mobile number not found!");
            return false;
        }

        // Perform transaction
        double senderNewBalance = sender.getWalletBalance() - amount;
        double receiverNewBalance = receiver.getWalletBalance() + amount;

        // Update both balances
        if (userDAO.updateWalletBalance(senderMobile, senderNewBalance) &&
            userDAO.updateWalletBalance(receiverMobile, receiverNewBalance)) {
            
            // Insert transaction record
            Transaction transaction = new Transaction(senderMobile, receiverMobile, amount, "SEND_MONEY");
            transactionDAO.insertTransaction(transaction);
            
            System.out.println("✓ Successfully sent ₹" + amount + " to " + receiver.getFullName() + "!");
            return true;
        }

        System.out.println("✗ Failed to send money!");
        return false;
    }

    /**
     * Recharge mobile
     * @param mobileNumber User's mobile number
     * @param amount Recharge amount
     * @return true if recharge successful
     */
    public boolean rechargeMobile(String mobileNumber, double amount) {
        // Validate minimum recharge amount
        if (amount < 10) {
            System.out.println("✗ Minimum recharge amount is ₹10!");
            return false;
        }

        if (amount > 10000) {
            System.out.println("✗ Maximum recharge amount is ₹10000!");
            return false;
        }

        User user = userDAO.getUserByMobile(mobileNumber);
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }

        // Check balance
        if (user.getWalletBalance() < amount) {
            System.out.println("✗ Insufficient wallet balance!");
            System.out.println("  Available balance: ₹" + user.getWalletBalance());
            return false;
        }

        double newBalance = user.getWalletBalance() - amount;

        // Update wallet balance
        if (userDAO.updateWalletBalance(mobileNumber, newBalance)) {
            // Insert transaction record
            Transaction transaction = new Transaction(mobileNumber, mobileNumber, amount, "RECHARGE");
            transactionDAO.insertTransaction(transaction);
            System.out.println("✓ Mobile recharged with ₹" + amount + "!");
            return true;
        }

        System.out.println("✗ Failed to recharge mobile!");
        return false;
    }

    /**
     * Get user's wallet balance
     * @param mobileNumber User's mobile number
     * @return Wallet balance or -1 if user not found
     */
    public double getWalletBalance(String mobileNumber) {
        User user = userDAO.getUserByMobile(mobileNumber);
        if (user != null) {
            return user.getWalletBalance();
        }
        return -1;
    }

    /**
     * Get user's transaction history
     * @param mobileNumber User's mobile number
     * @return List of transactions
     */
    public List<Transaction> getTransactionHistory(String mobileNumber) {
        return transactionDAO.getTransactionHistory(mobileNumber);
    }

    /**
     * Get last N transactions
     * @param mobileNumber User's mobile number
     * @param limit Number of transactions
     * @return List of last N transactions
     */
    public List<Transaction> getLastTransactions(String mobileNumber, int limit) {
        return transactionDAO.getLastTransactions(mobileNumber, limit);
    }

    // ADMIN FEATURES

    /**
     * Get all users (Admin only)
     * @return List of all users
     */
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    /**
     * Get all transactions (Admin only)
     * @return List of all transactions
     */
    public List<Transaction> getAllTransactions() {
        return transactionDAO.getAllTransactions();
    }

    /**
     * Get user by mobile number (Admin only)
     * @param mobileNumber Mobile number to search
     * @return User object if found
     */
    public User searchUserByMobile(String mobileNumber) {
        return userDAO.getUserByMobile(mobileNumber);
    }

    /**
     * Get total wallet balance in system (Admin only)
     * @return Total wallet balance
     */
    public double getTotalWalletBalance() {
        return userDAO.getTotalWalletBalance();
    }
}
