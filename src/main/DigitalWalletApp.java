package main;

import service.WalletService;
import model.User;
import model.Transaction;
import java.util.List;
import java.util.Scanner;

/**
 * Digital Wallet Application - Main Entry Point
 * Console-based UI for Digital Wallet System
 */
public class DigitalWalletApp {
    private static WalletService walletService;
    private static Scanner scanner;
    private static User loggedInUser;

    public static void main(String[] args) {
        walletService = new WalletService();
        scanner = new Scanner(System.in);

        displayWelcome();

        while (true) {
            displayMainMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    System.out.println("\n" + repeatChar("=", 50));
                    System.out.println("Thank you for using Digital Wallet! Goodbye!");
                    System.out.println(repeatChar("=", 50));
                    scanner.close();
                    return;
                default:
                    System.out.println("✗ Invalid choice! Please try again.");
            }
        }
    }

    /**
     * Display welcome message
     */
    private static void displayWelcome() {
        System.out.println("\n" + repeatChar("=", 60));
        System.out.println(centerText("DIGITAL WALLET SYSTEM", 60));
        System.out.println(centerText("Simplified Payment Solution", 60));
        System.out.println(repeatChar("=", 60) + "\n");
    }

    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        System.out.println("\n" + repeatChar("-", 50));
        System.out.println("MAIN MENU");
        System.out.println(repeatChar("-", 50));
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println(repeatChar("-", 50));
        System.out.print("Enter choice: ");
    }

    /**
     * User registration
     */
    private static void registerUser() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("USER REGISTRATION", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter Mobile Number (10 digits): ");
        String mobileNumber = scanner.nextLine();

        // Validate mobile number
        if (!isValidMobile(mobileNumber)) {
            System.out.println("✗ Invalid mobile number! Must be 10 digits.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.print("Confirm Password: ");
        String confirmPassword = scanner.nextLine();

        if (!password.equals(confirmPassword)) {
            System.out.println("✗ Passwords don't match!");
            return;
        }

        if (walletService.registerUser(fullName, mobileNumber, email, password, "USER")) {
            System.out.println("\n✓ Registration successful! You can now login.");
        } else {
            System.out.println("\n✗ Registration failed!");
        }
    }

    /**
     * User login
     */
    private static void loginUser() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("USER LOGIN", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter Mobile Number: ");
        String mobileNumber = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        loggedInUser = walletService.loginUser(mobileNumber, password);

        if (loggedInUser != null) {
            System.out.println("\n✓ Login successful!");
            System.out.println("Welcome, " + loggedInUser.getFullName() + "!\n");

            if ("ADMIN".equals(loggedInUser.getRole())) {
                adminMenu();
            } else {
                userMenu();
            }
        } else {
            System.out.println("✗ Invalid mobile number or password!");
        }
    }

    /**
     * User menu after login
     */
    private static void userMenu() {
        while (true) {
            System.out.println("\n" + repeatChar("-", 50));
            System.out.println("USER MENU");
            System.out.println(repeatChar("-", 50));
            System.out.println("1. Add Money to Wallet");
            System.out.println("2. Send Money to Another User");
            System.out.println("3. Recharge Mobile");
            System.out.println("4. View Transaction History");
            System.out.println("5. Check Wallet Balance");
            System.out.println("6. View Last 5 Transactions");
            System.out.println("7. Logout");
            System.out.println(repeatChar("-", 50));
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    addMoneyMenu();
                    break;
                case 2:
                    sendMoneyMenu();
                    break;
                case 3:
                    rechargeMenu();
                    break;
                case 4:
                    viewTransactionHistory();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewLastTransactions();
                    break;
                case 7:
                    System.out.println("\n✓ Logged out successfully!");
                    loggedInUser = null;
                    return;
                default:
                    System.out.println("✗ Invalid choice!");
            }
        }
    }

    /**
     * Admin menu after login
     */
    private static void adminMenu() {
        while (true) {
            System.out.println("\n" + repeatChar("-", 50));
            System.out.println("ADMIN MENU");
            System.out.println(repeatChar("-", 50));
            System.out.println("1. View All Users");
            System.out.println("2. View Total Wallet Balance in System");
            System.out.println("3. View All Transactions");
            System.out.println("4. Search User by Mobile Number");
            System.out.println("5. Logout");
            System.out.println(repeatChar("-", 50));
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    viewTotalBalance();
                    break;
                case 3:
                    viewAllTransactions();
                    break;
                case 4:
                    searchUser();
                    break;
                case 5:
                    System.out.println("\n✓ Logged out successfully!");
                    loggedInUser = null;
                    return;
                default:
                    System.out.println("✗ Invalid choice!");
            }
        }
    }

    /**
     * Add money to wallet
     */
    private static void addMoneyMenu() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("ADD MONEY TO WALLET", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter amount to add (₹): ");
        double amount = getDoubleInput();

        walletService.addMoneyToWallet(loggedInUser.getMobileNumber(), amount);
    }

    /**
     * Send money to another user
     */
    private static void sendMoneyMenu() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("SEND MONEY", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter receiver's mobile number: ");
        String receiverMobile = scanner.nextLine();

        if (!isValidMobile(receiverMobile)) {
            System.out.println("✗ Invalid mobile number!");
            return;
        }

        System.out.print("Enter amount to send (₹): ");
        double amount = getDoubleInput();

        walletService.sendMoneyToUser(loggedInUser.getMobileNumber(), receiverMobile, amount);
    }

    /**
     * Recharge mobile
     */
    private static void rechargeMenu() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("MOBILE RECHARGE", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter recharge amount (₹10 - ₹10000): ");
        double amount = getDoubleInput();

        walletService.rechargeMobile(loggedInUser.getMobileNumber(), amount);
    }

    /**
     * View transaction history
     */
    private static void viewTransactionHistory() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("TRANSACTION HISTORY", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        List<Transaction> transactions = walletService.getTransactionHistory(loggedInUser.getMobileNumber());

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println(repeatChar("-", 120));
            System.out.printf("%-8s %-15s %-20s %-20s %-15s %-20s\n", 
                "Txn ID", "Type", "From", "To", "Amount (₹)", "Date");
            System.out.println(repeatChar("-", 120));

            for (Transaction t : transactions) {
                System.out.printf("%-8d %-15s %-20s %-20s %-15.2f %-20s\n",
                    t.getTxnId(),
                    t.getTxnType(),
                    t.getSenderMobile(),
                    t.getReceiverMobile(),
                    t.getAmount(),
                    t.getTxnDate().toString());
            }
            System.out.println(repeatChar("-", 120));
        }
    }

    /**
     * Check wallet balance
     */
    private static void checkBalance() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("WALLET BALANCE", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        double balance = walletService.getWalletBalance(loggedInUser.getMobileNumber());
        System.out.println("Current Balance: ₹" + String.format("%.2f", balance));
    }

    /**
     * View last 5 transactions
     */
    private static void viewLastTransactions() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("LAST 5 TRANSACTIONS", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        List<Transaction> transactions = walletService.getLastTransactions(loggedInUser.getMobileNumber(), 5);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println(repeatChar("-", 120));
            System.out.printf("%-8s %-15s %-20s %-20s %-15s %-20s\n", 
                "Txn ID", "Type", "From", "To", "Amount (₹)", "Date");
            System.out.println(repeatChar("-", 120));

            for (Transaction t : transactions) {
                System.out.printf("%-8d %-15s %-20s %-20s %-15.2f %-20s\n",
                    t.getTxnId(),
                    t.getTxnType(),
                    t.getSenderMobile(),
                    t.getReceiverMobile(),
                    t.getAmount(),
                    t.getTxnDate().toString());
            }
            System.out.println(repeatChar("-", 120));
        }
    }

    /**
     * View all users (Admin only)
     */
    private static void viewAllUsers() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("ALL USERS", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        List<User> users = walletService.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            System.out.println(repeatChar("-", 140));
            System.out.printf("%-8s %-20s %-15s %-25s %-15s %-15s\n", 
                "User ID", "Full Name", "Mobile", "Email", "Balance (₹)", "Role");
            System.out.println(repeatChar("-", 140));

            for (User user : users) {
                System.out.printf("%-8d %-20s %-15s %-25s %-15.2f %-15s\n",
                    user.getUserId(),
                    user.getFullName(),
                    user.getMobileNumber(),
                    user.getEmail(),
                    user.getWalletBalance(),
                    user.getRole());
            }
            System.out.println(repeatChar("-", 140));
            System.out.println("Total Users: " + users.size());
        }
    }

    /**
     * View total wallet balance in system (Admin only)
     */
    private static void viewTotalBalance() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("TOTAL WALLET BALANCE", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        double totalBalance = walletService.getTotalWalletBalance();
        System.out.println("Total Wallet Balance in System: ₹" + String.format("%.2f", totalBalance));
    }

    /**
     * View all transactions (Admin only)
     */
    private static void viewAllTransactions() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("ALL TRANSACTIONS", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        List<Transaction> transactions = walletService.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println(repeatChar("-", 120));
            System.out.printf("%-8s %-15s %-20s %-20s %-15s %-20s\n", 
                "Txn ID", "Type", "From", "To", "Amount (₹)", "Date");
            System.out.println(repeatChar("-", 120));

            for (Transaction t : transactions) {
                System.out.printf("%-8d %-15s %-20s %-20s %-15.2f %-20s\n",
                    t.getTxnId(),
                    t.getTxnType(),
                    t.getSenderMobile(),
                    t.getReceiverMobile(),
                    t.getAmount(),
                    t.getTxnDate().toString());
            }
            System.out.println(repeatChar("-", 120));
            System.out.println("Total Transactions: " + transactions.size());
        }
    }

    /**
     * Search user by mobile (Admin only)
     */
    private static void searchUser() {
        System.out.println("\n" + repeatChar("=", 50));
        System.out.println(centerText("SEARCH USER", 50));
        System.out.println(repeatChar("=", 50) + "\n");

        System.out.print("Enter mobile number to search: ");
        String mobileNumber = scanner.nextLine();

        User user = walletService.searchUserByMobile(mobileNumber);

        if (user != null) {
            System.out.println("\n" + repeatChar("-", 50));
            System.out.println("User ID: " + user.getUserId());
            System.out.println("Full Name: " + user.getFullName());
            System.out.println("Mobile: " + user.getMobileNumber());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Wallet Balance: ₹" + String.format("%.2f", user.getWalletBalance()));
            System.out.println("Role: " + user.getRole());
            System.out.println(repeatChar("-", 50));
        } else {
            System.out.println("✗ User not found!");
        }
    }

    // UTILITY METHODS

    /**
     * Get integer input from user
     */
    private static int getIntInput() {
        try {
            int input = Integer.parseInt(scanner.nextLine());
            return input;
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a number.");
            return -1;
        }
    }

    /**
     * Get double input from user
     */
    private static double getDoubleInput() {
        try {
            double input = Double.parseDouble(scanner.nextLine());
            return input;
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a valid amount.");
            return -1;
        }
    }

    /**
     * Validate mobile number (10 digits)
     */
    private static boolean isValidMobile(String mobile) {
        return mobile.matches("\\d{10}");
    }

    /**
     * Repeat a character N times
     */
    private static String repeatChar(String c, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    /**
     * Center text in a given width
     */
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            sb.append(" ");
        }
        sb.append(text);
        return sb.toString();
    }
}
