# IT1214 - Student Grade Management System

A console-based Java application developed as part of the ICA-03 assignment. This system transitions a private educational institute from manual paper/spreadsheet records to a digital, structured student academic record management platform.

# Project Purpose
The primary objective of this project is to allow educators to digitally store, manage, and retrieve student information effectively. The system demonstrates the practical application of Object-Oriented Programming (OOP) principles in Java, such as encapsulation, data abstraction, and clean separation of concerns, alongside professional version control workflows using GitHub.

# Features
- **Add New Student Records:** Seamlessly input student details including Student ID, Name, and Marks with robust input validation.
- **Duplicate ID Prevention:** Automatically checks the database to ensure no two students share the same ID.
- **Display All Records:** View a clean, formatted list of all registered students and their respective scores.
- **Targeted Search:** Instantly locate and display a specific student's record using their unique Student ID.
- **Class Average Calculation:** Dynamically compute and display the average marks of all students currently registered in the system.

# OOP Principles Demonstrated
- **Encapsulation:** The `Student` class keeps data fields (`studentId`, `name`, `marks`) private, exposing them only via public getter methods and constructors to ensure data integrity.
- **Abstraction & Separation of Concerns:** The `Application` class abstracts the data storage layer (using an `ArrayList`) and business logic away from the user interface handled in the `Main` class.

# How to Run the Program

# Prerequisites
- Java Development Kit (JDK) installed on your system.
- Command Prompt or Terminal access.

# Execution Steps
1. **Open the Terminal/Command Prompt** and navigate to the project folder:
   ```bash
   cd path/to/IT1214-Student-Grade-System
   javac Main.java
   java Main