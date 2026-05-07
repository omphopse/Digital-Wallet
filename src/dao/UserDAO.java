package dao;

import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * User Data Access Object (DAO)
 * Handles all database operations related to User
 */
public class UserDAO {

    /**
     * Register new user
     * @param user User object with details
     * @return true if registration successful, false otherwise
     */
    public boolean registerUser(User user) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "INSERT INTO users (full_name, mobile_number, email, password, wallet_balance, role) VALUES (?, ?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, user.getFullName());
            stmt.setString(2, user.getMobileNumber());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getPassword());
            stmt.setDouble(5, user.getWalletBalance());
            stmt.setString(6, user.getRole());

            int result = stmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                System.out.println("✗ Mobile number already registered!");
            } else {
                System.out.println("✗ Error during registration: " + e.getMessage());
            }
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Login user with mobile and password
     * @param mobileNumber User's mobile number
     * @param password User's password
     * @return User object if login successful, null otherwise
     */
    public User loginUser(String mobileNumber, String password) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE mobile_number = ? AND password = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, mobileNumber);
            stmt.setString(2, password);

            rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("mobile_number"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getDouble("wallet_balance"),
                        rs.getString("role")
                );
                return user;
            }

        } catch (SQLException e) {
            System.out.println("✗ Login error: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /**
     * Get user by mobile number
     * @param mobileNumber User's mobile number
     * @return User object if found, null otherwise
     */
    public User getUserByMobile(String mobileNumber) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE mobile_number = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, mobileNumber);

            rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("mobile_number"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getDouble("wallet_balance"),
                        rs.getString("role")
                );
                return user;
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching user: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /**
     * Get all users
     * @return List of all users
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM users";
            stmt = conn.prepareStatement(sql);

            rs = stmt.executeQuery();

            while (rs.next()) {
                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("mobile_number"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getDouble("wallet_balance"),
                        rs.getString("role")
                );
                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching users: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return users;
    }

    /**
     * Update wallet balance
     * @param mobileNumber User's mobile number
     * @param newBalance New wallet balance
     * @return true if update successful, false otherwise
     */
    public boolean updateWalletBalance(String mobileNumber, double newBalance) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "UPDATE users SET wallet_balance = ? WHERE mobile_number = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, newBalance);
            stmt.setString(2, mobileNumber);

            int result = stmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            System.out.println("✗ Error updating wallet: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Get total wallet balance in system
     * @return Total balance of all users
     */
    public double getTotalWalletBalance() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT SUM(wallet_balance) as total FROM users";
            stmt = conn.prepareStatement(sql);

            rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching total balance: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0.0;
    }

    /**
     * Check if mobile number exists
     * @param mobileNumber Mobile number to check
     * @return true if exists, false otherwise
     */
    public boolean isMobileExists(String mobileNumber) {
        return getUserByMobile(mobileNumber) != null;
    }
}
