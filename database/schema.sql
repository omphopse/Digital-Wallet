-- Digital Wallet System Database Schema
-- MySQL Database Setup

-- Create Database
CREATE DATABASE IF NOT EXISTS digital_wallet;
USE digital_wallet;

-- Users Table
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    mobile_number VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    wallet_balance DOUBLE DEFAULT 0,
    role VARCHAR(10) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Transactions Table
CREATE TABLE transactions (
    txn_id INT AUTO_INCREMENT PRIMARY KEY,
    sender_mobile VARCHAR(15) NOT NULL,
    receiver_mobile VARCHAR(15) NOT NULL,
    amount DOUBLE NOT NULL,
    txn_type VARCHAR(30) NOT NULL,
    txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_mobile) REFERENCES users(mobile_number),
    FOREIGN KEY (receiver_mobile) REFERENCES users(mobile_number),
    INDEX idx_sender (sender_mobile),
    INDEX idx_receiver (receiver_mobile),
    INDEX idx_date (txn_date)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert Initial Admin User
INSERT INTO users (full_name, mobile_number, email, password, wallet_balance, role) 
VALUES ('Admin User', '9999999999', 'admin@digitalwallet.com', 'admin123', 1000000, 'ADMIN');

-- Insert Sample Users (Optional - for testing)
INSERT INTO users (full_name, mobile_number, email, password, wallet_balance, role) 
VALUES 
('John Doe', '9876543210', 'john@email.com', 'john123', 5000, 'USER'),
('Jane Smith', '9876543211', 'jane@email.com', 'jane123', 10000, 'USER'),
('Bob Wilson', '9876543212', 'bob@email.com', 'bob123', 7500, 'USER');

-- Insert Sample Transactions (Optional - for demonstration)
INSERT INTO transactions (sender_mobile, receiver_mobile, amount, txn_type) 
VALUES 
('9876543210', '9876543210', 5000, 'ADD_MONEY'),
('9876543210', '9876543211', 1000, 'SEND_MONEY'),
('9876543211', '9876543211', 2000, 'ADD_MONEY'),
('9876543212', '9876543212', 500, 'RECHARGE');

-- Display Tables Structure
SHOW TABLES;
DESC users;
DESC transactions;

-- Check data
SELECT * FROM users;
SELECT * FROM transactions;
