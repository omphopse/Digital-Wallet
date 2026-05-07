#!/bin/bash
# Digital Wallet System - Compile Script (Linux/Mac)

echo ""
echo "=== Digital Wallet System - Compilation ==="
echo ""

# Check if lib directory exists
if [ ! -d "lib" ]; then
    echo "Error: lib folder not found!"
    echo "Please download MySQL Connector/J and place it in the lib folder."
    exit 1
fi

# Find MySQL Driver JAR
jarfile=$(find lib -name "mysql-connector-java-*.jar" | head -1)

if [ -z "$jarfile" ]; then
    echo "Error: MySQL Connector/J JAR file not found in lib folder!"
    echo "Download from: https://dev.mysql.com/downloads/connector/j/"
    exit 1
fi

echo "Found MySQL Driver: $jarfile"
echo ""

# Create bin directory if it doesn't exist
if [ ! -d "bin" ]; then
    mkdir bin
    echo "Created bin directory"
fi

echo "Compiling Java files..."
echo ""

# Compile all Java files
javac -d bin -cp "$jarfile" src/model/*.java src/dao/*.java src/service/*.java src/main/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, execute: ./run.sh"
else
    echo ""
    echo "✗ Compilation failed!"
    exit 1
fi
