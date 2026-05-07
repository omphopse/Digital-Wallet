package model;

/**
 * User Model Class
 * Represents a user in the Digital Wallet System
 */
public class User {
    private int userId;
    private String fullName;
    private String mobileNumber;
    private String email;
    private String password;
    private double walletBalance;
    private String role; // USER or ADMIN

    // Constructor without ID (for registration)
    public User(String fullName, String mobileNumber, String email, String password, String role) {
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.password = password;
        this.walletBalance = 0.0;
        this.role = role;
    }

    // Constructor with ID (for database retrieval)
    public User(int userId, String fullName, String mobileNumber, String email, 
                String password, double walletBalance, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.password = password;
        this.walletBalance = walletBalance;
        this.role = role;
    }

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(double walletBalance) {
        this.walletBalance = walletBalance;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", fullName='" + fullName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", email='" + email + '\'' +
                ", walletBalance=" + walletBalance +
                ", role='" + role + '\'' +
                '}';
    }
}
