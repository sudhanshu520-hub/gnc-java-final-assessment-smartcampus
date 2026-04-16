# Smart Campus Management System

A **Java-based console application** developed as part of a **Java Developer Intern project scenario** to manage students, courses, and enrollments efficiently.

This project demonstrates core Java concepts including **OOP, Collections, Exception Handling, Multithreading, and File Handling**.

---

##  Project Overview

The **Smart Campus Management System** is a menu-driven application that allows an admin to:

* Manage student records
* Manage course details
* Enroll students in multiple courses
* Handle invalid inputs safely
* Process enrollments asynchronously using threads
* Save student data to a file

The goal of this project is to simulate a real-world campus management workflow in a reliable and scalable way.

---

##  Features

### Student Management

* Add student details
* View all students
* Store:

  * `studentId`
  * `name`
  * `email`

### Course Management

* Add course details
* Store:

  * `courseId`
  * `courseName`
  * `fee`

### Enrollment System

* Enroll a student in multiple courses
* Uses `HashMap` and `ArrayList`
* View enrollment details

### Exception Handling

* Handles invalid menu choices
* Handles invalid numeric input
* Custom exception implementation

### Multithreading

* Simulates enrollment processing using `Thread`
* Processes requests asynchronously

### File Handling

* Saves student data into `students.txt`

---

## 🛠 Technologies Used

* Java
* OOP Concepts
* Collections Framework
* Exception Handling
* Multithreading
* File Handling
* VS Code / IntelliJ IDEA

---

##  Project Structure

```text
SmartCampusSystem/
│
├── Student.java
├── Course.java
├── InvalidInputException.java
├── EnrollmentThread.java
├── SmartCampusSystem.java
└── README.md
```

---

##  How to Run

### Compile the files

```bash
javac *.java
```

### Run the application

```bash
java SmartCampusSystem
```

For Windows PowerShell:

```bash
javac Student.java Course.java InvalidInputException.java EnrollmentThread.java SmartCampusSystem.java
java SmartCampusSystem
```

---

##  Menu Options

```text
1. Add Student
2. Add Course
3. Enroll Student
4. View Students
5. View Enrollments
6. Save Data
7. Exit
```

---

##  Concepts Demonstrated

This project demonstrates:

* Classes and Objects
* Constructors
* Encapsulation
* Collections (`HashMap`, `ArrayList`)
* Custom Exceptions
* Multithreading (`Thread`)
* File Handling (`FileWriter`)
* Menu Driven Program

---

##  Learning Outcome

This project is useful for:

* Java internship assignments
* College mini projects
* OOP practicals
* Resume / GitHub portfolio projects

---

##  Author

**Sudhanshu Pandey**
Java Developer Intern Project
