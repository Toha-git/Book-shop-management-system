# 📚 Book Shop Management System

A Java Swing desktop application for managing a bookshop inventory — supports **Physical Books** and **Audio Books**, with file persistence.

---

## 🖥️ Requirements

- Java JDK **8 or higher** installed
- Terminal / Command Prompt

Check your Java version:
```bash
java -version
```

---

## 🚀 How to Run

### 1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
cd YOUR_REPO_NAME
```

### 2. Compile
```bash
javac -cp . entity/*.java interfaces/*.java manager/*.java files/*.java gui/*.java Start.java
```

### 3. Run
```bash
java -cp . Start
```

> ⚠️ **Important:** Always run from the **root** of the project folder (where `Start.java` is), not from inside a subfolder.

---

## 📁 Project Structure

```
├── Start.java              ← Entry point
├── entity/
│   ├── Book.java           ← Abstract base class
│   ├── AudioBook.java      ← Audio book (duration, format)
│   ├── PhysicalBook.java   ← Physical book (dimensions, weight)
│   ├── Customer.java
│   └── Payment.java
├── manager/
│   ├── Inventory.java      ← Stores all books (dynamic ArrayList)
│   ├── Cart.java           ← Shopping cart
│   └── BookItem.java       ← Cart item
├── interfaces/
│   └── IInventoryOperations.java
├── gui/
│   └── InventoryPage.java  ← Swing GUI
└── files/
    ├── FileIO.java         ← Reads/writes .txt files
    ├── PhysicalBook.txt    ← Saved physical book data
    └── AudioBook.txt       ← Saved audio book data
```

---

## ✨ Features

- Add **Physical Books** and **Audio Books** via GUI
- **Update** any book by its ID
- **Save** inventory to file (persisted between sessions)
- Inventory displayed live in a scrollable panel
