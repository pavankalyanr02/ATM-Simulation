# Bank Management System (Core Java + MySQL + JDBC)

## 📌 Description
A console-based Bank Management System built using Core Java, MySQL, and JDBC.
The project demonstrates database connectivity, CRUD operations, and clean architecture.

## 🛠 Technologies Used
- Core Java
- MySQL
- JDBC
- VS Code

## ⚙ Features
- Create bank account
- View all accounts
- JDBC-based database connectivity

## 🗄 Database Setup
```sql
CREATE DATABASE bank_db;
USE bank_db;

CREATE TABLE accounts (
    acc_no INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    balance DOUBLE
);"# Bank-Management-System" 
