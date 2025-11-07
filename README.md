# LMS
 
 
#  Library Management System (Java + Swing + MySQL)

A simple Library Management System built using:

- Java (JDK 23 or later)
- Java Swing (GUI)
- MySQL Workbench / XAMPP MySQL server
- MySQL Connector/J (mysql-connector-j-9.5.0.jar)
- VS Code or IntelliJ / Eclipse

 

##  Features

| Feature | Description |
|---------|-------------|
|  Add Book | Insert new book into database |
|  Update Book | Edit details of an existing book |
|  Delete Book | Remove a book from database |
|  Search Book | Search by title or author |
|  View All Books | Display database records in JTable |



##  Project Structure



project/
│── src/
│   ├── App.java
│   ├── DBConnection.java
│   ├── BookForm.java
│
│── lib/
│   └── mysql-connector-j-9.5.0.jar
│
└── README.md




##  Setup Instructions

###  1. Install Requirements
- Java (JDK) → https://www.oracle.com/java/technologies/downloads/
- VS Code + Java Extensions
- MySQL Workbench

###  2. Create Database

Run this SQL script inside MySQL Workbench:

```sql
CREATE DATABASE library_db;
USE library_db;

CREATE TABLE  books (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  author VARCHAR(255),
  publisher VARCHAR(255),
  year_published INT,
  isbn VARCHAR(50),
  quantity INT DEFAULT 1
);

INSERT INTO books (title, author, publisher, year_published, isbn, quantity)
VALUES ('Clean Code', 'Robert C. Martin', 'Prentice Hall', 2008, '9780132350884', 3);



##  Update DB Connection (DBConnection.java)

Modify username/password based on your MySQL setup:

```java
String url = "jdbc:mysql://localhost:3306/library_db";
String user = "root";          
String password = "1234";      // change to your MySQL password
```

---

##  Running the Project (VS Code Terminal)

### Step 1: Compile

```
javac -d bin -cp "lib/mysql-connector-j-9.5.0.jar" src/*.java
```

### Step 2: Run

```
java -cp "bin;lib/mysql-connector-j-9.5.0.jar" App
```

 If connected successfully, the UI will appear.







