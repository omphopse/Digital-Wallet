package dao;

import model.Transaction;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Transaction Data Access Object (DAO)
 * Handles all database operations related to Transaction
 */
public class TransactionDAO {

    /**
     * Insert new transaction
     * @param transaction Transaction object
     * @return true if insertion successful, false otherwise
     */
    public boolean insertTransaction(Transaction transaction) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "INSERT INTO transactions (sender_mobile, receiver_mobile, amount, txn_type) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, transaction.getSenderMobile());
            stmt.setString(2, transaction.getReceiverMobile());
            stmt.setDouble(3, transaction.getAmount());
            stmt.setString(4, transaction.getTxnType());

            int result = stmt.executeUpdate();
            return result > 0;

        } catch (SQLException e) {
            System.out.println("✗ Error inserting transaction: " + e.getMessage());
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
     * Get all transactions
     * @return List of all transactions
     */
    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions ORDER BY txn_date DESC";
            stmt = conn.prepareStatement(sql);

            rs = stmt.executeQuery();

            while (rs.next()) {
                // Convert timestamp to LocalDateTime
                Timestamp sqlTimestamp = rs.getTimestamp("txn_date");
                LocalDateTime txnDate = sqlTimestamp != null ? 
                    sqlTimestamp.toLocalDateTime() : LocalDateTime.now();

                Transaction transaction = new Transaction(
                        rs.getInt("txn_id"),
                        rs.getString("sender_mobile"),
                        rs.getString("receiver_mobile"),
                        rs.getDouble("amount"),
                        rs.getString("txn_type"),
                        txnDate
                );
                transactions.add(transaction);
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching transactions: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return transactions;
    }

    /**
     * Get transaction history for a user
     * @param mobileNumber User's mobile number
     * @return List of transactions for the user
     */
    public List<Transaction> getTransactionHistory(String mobileNumber) {
        List<Transaction> transactions = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions WHERE sender_mobile = ? OR receiver_mobile = ? ORDER BY txn_date DESC";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, mobileNumber);
            stmt.setString(2, mobileNumber);

            rs = stmt.executeQuery();

            while (rs.next()) {
                // Convert timestamp to LocalDateTime
                Timestamp sqlTimestamp = rs.getTimestamp("txn_date");
                LocalDateTime txnDate = sqlTimestamp != null ? 
                    sqlTimestamp.toLocalDateTime() : LocalDateTime.now();

                Transaction transaction = new Transaction(
                        rs.getInt("txn_id"),
                        rs.getString("sender_mobile"),
                        rs.getString("receiver_mobile"),
                        rs.getDouble("amount"),
                        rs.getString("txn_type"),
                        txnDate
                );
                transactions.add(transaction);
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching transaction history: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return transactions;
    }

    /**
     * Get last N transactions for a user
     * @param mobileNumber User's mobile number
     * @param limit Number of transactions to fetch
     * @return List of last N transactions
     */
    public List<Transaction> getLastTransactions(String mobileNumber, int limit) {
        List<Transaction> transactions = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions WHERE sender_mobile = ? OR receiver_mobile = ? ORDER BY txn_date DESC LIMIT ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, mobileNumber);
            stmt.setString(2, mobileNumber);
            stmt.setInt(3, limit);

            rs = stmt.executeQuery();

            while (rs.next()) {
                // Convert timestamp to LocalDateTime
                Timestamp sqlTimestamp = rs.getTimestamp("txn_date");
                LocalDateTime txnDate = sqlTimestamp != null ? 
                    sqlTimestamp.toLocalDateTime() : LocalDateTime.now();

                Transaction transaction = new Transaction(
                        rs.getInt("txn_id"),
                        rs.getString("sender_mobile"),
                        rs.getString("receiver_mobile"),
                        rs.getDouble("amount"),
                        rs.getString("txn_type"),
                        txnDate
                );
                transactions.add(transaction);
            }

        } catch (SQLException e) {
            System.out.println("✗ Error fetching last transactions: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DBConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return transactions;
    }
}
