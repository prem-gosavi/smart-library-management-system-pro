# 📚 Smart Library Management System (Java)

A professional **console-based Library Management System** developed in **Java** using **Object-Oriented Programming (OOP)** principles and optimized with **Data Structures**.

This project simulates a real-world library where books, students, book issuing, returns, reports, automatic fine calculation, and optimized searching are managed through a menu-driven interface.

---

# 🚀 Version

**Current Version:** **v2.0**

✅ Stable Release

---

# ✨ Features

## 📖 Book Management

- Add Book
- Display All Books
- Search Book by ID
- Search Book by Name Prefix (Trie)
- Update Book Details
- Delete Book
- Display Books in Sorted Order (BST / TreeMap)

---

## 👨‍🎓 Student Management

- Add Student
- Display All Students
- Search Student by ID
- Update Student Details
- Delete Student
- Display Students With Books
- Display Students Without Books
- Count Total Students

---

## 📚 Book Issue System

- Issue Book to Student
- Prevent Duplicate Book Issue
- Automatic Issue Date
- Automatic Due Date (7 Days)

---

## 🔄 Return Book System

- Return Issued Book
- Automatic Return Date
- Automatic Fine Calculation
- Late Return Detection

---

## 📊 Reports

- Total Books
- Total Students
- Total Issued Books
- Students With Issued Books
- Students Without Issued Books

---

## ✅ Input Validation

- Prevents Invalid Numeric Input
- User-Friendly Error Messages
- Safe Menu Navigation

---

# ⚙️ Data Structure Optimizations

### ✅ ArrayList

Used for storing Books, Students, and Issue Records.

### ✅ HashMap

Provides **fast searching** of Books and Students using their IDs.

### ✅ TreeMap (BST)

Maintains Books in **sorted order** for efficient display.

### ✅ Trie

Provides **Book Name Prefix Search**.

Example:

```
Input :

Ja

Output :

Java Programming
Java Complete Reference
Java Basics
```

---

# 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList
- HashMap
- TreeMap (BST)
- Trie
- LocalDate API
- Scanner
- Git
- GitHub

---

# 📂 Project Structure

```text
SmartLibraryManagement/
│
├── src/
│
├── main/
│      Main.java
│
├── model/
│      Book.java
│      Student.java
│      IssueRecord.java
│
├── service/
│      BookService.java
│      StudentService.java
│      IssueService.java
│      LibraryService.java
│
├── trie/
│      Trie.java
│      TrieNode.java
│
├── utils/
│      InputHelper.java
│
├── README.md
└── .gitignore
```

---

# ▶️ How to Run

1. Clone the repository.

```bash
git clone <repository-url>
```

2. Open the project in VS Code (or any Java IDE).

3. Compile the project.

4. Run `Main.java`.

5. Use the menu to manage Books, Students, Issue/Return Books, and Reports.

---

# 🎯 Learning Outcomes

During this project I learned:

- Object-Oriented Programming (OOP)
- Java Collections Framework
- CRUD Operations
- Layered Architecture
- Input Validation
- HashMap Optimization
- BST (TreeMap)
- Trie Data Structure
- Date Handling using LocalDate
- Real-world Java Project Structure

---

# 📸 Screenshots

## 🏠 Main Menu

![Main Menu](screenshots/01-main-menu.png)

---

## 📖 Book Management

![Book Management](screenshots/02-book-management.png)

---

## 👨‍🎓 Student Management

![Student Management](screenshots/03-student-management.png)

---

## 📚 Issue Book

![Issue Book](screenshots/04-issue-book.png)

---

## 🔄 Return Book

![Return Book](screenshots/05-return-book.png)

---

## 📊 Reports

![Reports](screenshots/06-reports.png)

---

## 🔍 Trie Search

![Trie Search](screenshots/07-trie-search.png)

---

## 🌳 BST Sorted Books

![BST Sorted Books](screenshots/08-sorted-books.png)

---

# 🔮 Possible Future Enhancements

- Spring Boot REST API
- MySQL Database Integration
- React Frontend
- Authentication & Login System
- Admin Dashboard
- PDF Report Generation

---

# 👨‍💻 Developer

**Prem Gosavi**

🎓 BCA Student

💻 Java Developer

🌱 Currently Learning Full Stack Development & Data Structures

---

# ⭐ Project Status

✅ Project Completed

📌 Stable Release : v2.0