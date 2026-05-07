@REM Digital Wallet System - Compile Script (Windows)
@REM This script compiles all Java classes

@echo off
setlocal enabledelayedexpansion

echo.
echo === Digital Wallet System - Compilation ===
echo.

REM Check if lib directory exists
if not exist "lib" (
    echo Error: lib folder not found!
    echo Please download MySQL Connector/J and place it in the lib folder.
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

echo Found MySQL Driver: !jarfile!
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" (
    mkdir bin
    echo Created bin directory
)

echo Compiling Java files...
echo.

REM Compile all Java files
javac -d bin -cp "!jarfile!" src\model\*.java src\dao\*.java src\service\*.java src\main\*.java

if !errorlevel! equ 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo To run the application, execute: run.bat
) else (
    echo.
    echo ✗ Compilation failed!
    pause
    exit /b !errorlevel!
)

pause
