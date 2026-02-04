# 🎓 Student Management System

This is a comprehensive **JavaFX** application designed to manage student records, courses, and enrollments using a persistent **SQLite** database.

## ✨ Features
* **Full CRUD Operations**: Users can **Create, Read, Update, and Delete** student records through a graphical interface.
* **Persistent Database**: All data is stored in `project.db`, which includes pre-initialized tables for **Students**, **Courses**, and **Enrollments**.
* **Fixed Database Connectivity**: The project includes the **SQLite JDBC driver** in the system classpath to ensure seamless communication between Java and the database.
* **Modern UI**: A clean, centralized dashboard built with JavaFX for easy navigation between features.

## 🛠️ Tech Stack
* **Language**: Java 17
* **Framework**: JavaFX (OpenJFX 17)
* **Database**: SQLite (via JDBC)
* **Environment**: Replit (Nix-based)

## 🚀 Installation & Running
1.  **Configure Environment**: Ensure your `replit.nix` includes `openjfx17`, `java-bin`, and `sqlite-jdbc`.
2.  **Compile the App**: Open the **Shell** tab and run:
    ```bash
    javac Main.java
    ```
   
3.  **Run the App**: Launch the application using:
    ```bash
    java Main
    ```
   
4.  **Interact**: Switch to the **VNC viewer** tab to access the graphical user interface.

## 📂 Project Structure
* `Main.java`: The core application logic and JavaFX UI.
* `project.db`: The SQLite database file containing all student and course data.
* `replit.nix`: Configuration file for system-level dependencies.
