package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction Model Class
 * Represents a transaction in the Digital Wallet System
 */
public class Transaction {
    private int txnId;
    private String senderMobile;
    private String receiverMobile;
    private double amount;
    private String txnType; // ADD_MONEY, SEND_MONEY, RECHARGE
    private LocalDateTime txnDate;

    // Constructor without ID (for new transaction)
    public Transaction(String senderMobile, String receiverMobile, double amount, String txnType) {
        this.senderMobile = senderMobile;
        this.receiverMobile = receiverMobile;
        this.amount = amount;
        this.txnType = txnType;
        this.txnDate = LocalDateTime.now();
    }

    // Constructor with ID and date (for database retrieval)
    public Transaction(int txnId, String senderMobile, String receiverMobile, 
                      double amount, String txnType, LocalDateTime txnDate) {
        this.txnId = txnId;
        this.senderMobile = senderMobile;
        this.receiverMobile = receiverMobile;
        this.amount = amount;
        this.txnType = txnType;
        this.txnDate = txnDate;
    }

    // Getters and Setters
    public int getTxnId() {
        return txnId;
    }

    public void setTxnId(int txnId) {
        this.txnId = txnId;
    }

    public String getSenderMobile() {
        return senderMobile;
    }

    public void setSenderMobile(String senderMobile) {
        this.senderMobile = senderMobile;
    }

    public String getReceiverMobile() {
        return receiverMobile;
    }

    public void setReceiverMobile(String receiverMobile) {
        this.receiverMobile = receiverMobile;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTxnType() {
        return txnType;
    }

    public void setTxnType(String txnType) {
        this.txnType = txnType;
    }

    public LocalDateTime getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(LocalDateTime txnDate) {
        this.txnDate = txnDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Txn ID: %d | Type: %s | From: %s | To: %s | Amount: %.2f | Date: %s",
                txnId, txnType, senderMobile, receiverMobile, amount, txnDate.format(formatter));
    }
}
