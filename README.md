# Enterprise Banking Service Platform

A Windows desktop banking application developed using **Java, Swing, AWT, and SQL**.  
The project follows a layered architecture and demonstrates core banking operations and enterprise coding practices.

---

## Features
- User authentication
- Account management
- Transaction processing (deposit, withdraw, transfer)
- Transaction reports
- Audit logging
- Desktop UI using Java Swing & AWT

---

## Tech Stack
- Java  
- Swing, AWT  
- SQL (JDBC)  

---

## Project Structure
banking-desktop-app/
├── launcher/
├── config/
├── auth/
├── model/
├── dao/
├── service/
├── ui/
├── security/
├── utils/
└── exception/

---

## How to Run
1. Install Java JDK (8+)
2. Configure database in `DatabaseConfig.java`
3. Compile and run:
```bash
javac com/bankingsystem/**/*.java
java com.bankingsystem.launcher.WindowsAppLauncher
Purpose

This project is built for learning, practice, and portfolio demonstration of enterprise-level Java desktop application development.

Author

Bishwajeet Kumar Singh
