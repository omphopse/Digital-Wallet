#!/bin/bash
# Digital Wallet System - Run Script (Linux/Mac)

echo ""
echo "=== Digital Wallet System ==="
echo ""

# Check if bin directory exists
if [ ! -d "bin" ]; then
    echo "Error: bin folder not found!"
    echo "Please run compile.sh first to compile the project."
    exit 1
fi

# Find MySQL Driver JAR
jarfile=$(find lib -name "mysql-connector-java-*.jar" | head -1)

if [ -z "$jarfile" ]; then
    echo "Error: MySQL Connector/J JAR file not found in lib folder!"
    echo "Download from: https://dev.mysql.com/downloads/connector/j/"
    exit 1
fi

echo "Starting Digital Wallet Application..."
echo ""

# Run the application
java -cp "bin:$jarfile" main.DigitalWalletApp
