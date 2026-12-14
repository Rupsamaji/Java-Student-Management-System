# Java Student Management System

A beginner-friendly, menu-driven console application built with Java. It demonstrates object-oriented programming, collections, input validation, and basic CRUD operations.

## Features
- Add a student with ID, name, age, and course
- View all students
- Search by student ID
- Update student details
- Delete a student
- Prevent duplicate IDs and validate input

## Technologies
- Java (JDK 8 or later)
- ArrayList and Scanner
- Object-oriented programming

## Project structure
```
Java-Student-Management-System/
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── StudentManager.java
├── .gitignore
└── README.md
```

## Run locally
1. Install a JDK (8 or later).
2. Clone this repository.
3. Open a terminal in the project folder.
4. Compile:
   ```bash
   javac -d out src/*.java
   ```
5. Run:
   ```bash
   java -cp out Main
   ```

## Data storage
This learning project stores records in memory. Data is reset when the application exits. A database connection is intentionally not included so the CRUD and OOP fundamentals stay easy to understand.

## Concepts demonstrated
- Encapsulation using private fields
- Constructors, getters, and setters
- Separation of responsibilities across classes
- ArrayList for managing records
- Loops, switch statements, and exception-safe input handling

## Author
Rupsa Maji
