# student-result-management-system

This is a simple Java console application where a user can add, view, update, and delete student records.
The project uses Oracle Database (JDBC) for storing data.

## Features:

- Add a new student
- View student details
- Update student marks
- Delete a student
- Oracle database connection using JDBC

## Technologies Used

- Java
- Oracle Database XE
- JDBC (ojdbc17.jar)
- IntelliJ IDEA

## Project Structure:

src/
│── db/
│     └── DBConnection.java
│
│── model/
│     └── Student.java
│
│── dao/
│     └── StudentDAO.java
│
└── Main.java

## Database Setup

Before running the project, create this table:

CREATE TABLE students (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(50),
    course VARCHAR2(50),
    marks NUMBER
);

## Update username and password in DBconnection.java

private static final String USER = "username";    
private static final String PASS = "password";  

## How to Run the Project

- Install Oracle Database XE
- Add ojdbc17.jar to your project libraries
- Update database credentials
- Run Main.java

## Sample Menu Output

=== Student Result Management System ===
1. Add Student
2. View Student
3. Update Student Marks
4. Delete Student
5. Exit
Enter Choice:

## About This Project

This is a beginner-friendly Java project made to understand:

- How JDBC works
- How to connect Java with Oracle
- How CRUD operations are performed
- How to structure code using DAO pattern
