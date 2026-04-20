📚 Library Management System

A Java-based Library Management System with both Console and Swing GUI interfaces.
This project uses JDBC with MySQL to manage library operations like books, members, and issued records.

📌 Features
🔹 Console Application
- View Books
- View Members
- View Issued Books
- Add Book
- Update Book
- Delete Book
- Add Member
- Update Member
- Delete Member
- Add Issue
- Update Issue
- Delete Issue
🔹 GUI Application (Swing)
Tab-based interface:
- Books
- Members
- Issues
Perform CRUD operations:
- Add
- Update
- Delete
- Load Data
User-friendly dialog input using JOptionPane
🛠️ Technologies Used
Java (Core + Swing)
JDBC (Java Database Connectivity)
MySQL Database
AWT & Swing for GUI
🗄️ Database Setup

Create Database
CREATE DATABASE library_db;
USE library_db;

Create Tables
📖 Books Table
CREATE TABLE books (
    book_id VARCHAR(10) PRIMARY KEY,
    title VARCHAR(50),
    author VARCHAR(50),
    price INT
);
👥 Members Table
CREATE TABLE members (
    member_id VARCHAR(10) PRIMARY KEY,
    member_name VARCHAR(50),
    contact VARCHAR(15)
);
📦 Issues Table
CREATE TABLE issues (
    issue_id VARCHAR(10) PRIMARY KEY,
    book_id VARCHAR(10),
    member_id VARCHAR(10),
    issue_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);

⚙️ Configuration
Update your database credentials in both files:

static final String DB_URL = "jdbc:mysql://localhost:3306/library_db";
static final String USER = "root";
static final String PASS = "dbms";
▶️ How to Run
🔹 Compile
javac LibraryManagement1.java
javac LibraryGUI.java
🔹 Run Console Version
java librarymanagement.LibraryManagement1
🔹 Run GUI Version
java LibraryGUI
💡 Key Concepts Used
JDBC Connection
PreparedStatement
ResultSet Handling
CRUD Operations
Java Swing Components (JFrame, JTable, JButton)
Event Handling
🚀 Future Enhancements
🔐 Login Authentication System
🔍 Search & Filter Options
📅 Return Date & Fine Calculation
📊 Reports & Analytics
🌐 Web-based Version

👩‍💻 Author
Naveena
