@REM Digital Wallet System - Run Script (Windows)
@REM This script runs the Digital Wallet Application

@echo off
setlocal enabledelayedexpansion

echo.
echo === Digital Wallet System ===
echo.

REM Check if bin directory exists
if not exist "bin" (
    echo Error: bin folder not found!
    echo Please run compile.bat first to compile the project.
    pause
    exit /b 1
)

REM Check if MySQL Driver JAR exists
set jarfile=
for %%f in (lib\mysql-connector-java-*.jar) do (
    set "jarfile=%%f"
)

if "!jarfile!"=="" (
    echo Error: MySQL Connector/J JAR file not found in lib folder!
    echo Download from: https://dev.mysql.com/downloads/connector/j/
    pause
    exit /b 1
)

echo Starting Digital Wallet Application...
echo.

REM Run the application
java -cp "bin;!jarfile!" main.DigitalWalletApp

pause
