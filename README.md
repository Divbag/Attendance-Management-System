# Attendance Management System

A Java Swing and MySQL-based desktop application designed to digitize student attendance management for schools. The system provides separate workflows for administrators/coordinators and teachers, allowing them to manage student and teacher records, record attendance, view attendance reports, and export reports to Excel.

## Overview

The project addresses the limitations of paper-based attendance registers. In the traditional process, teachers manually record attendance, calculate totals, and submit periodic reports to the coordinator. This application centralizes student information and attendance records in a MySQL database and provides a graphical interface for daily operations.

## Features

### Authentication and Role-Based Access
- Login system connected to MySQL.
- Separate dashboards for administrators/coordinators and teachers.
- Role-based navigation and access.
- Credential validation before access is granted.

### Student Management
- Add student records.
- Automatically generate student admission numbers.
- Update and delete student information.
- Validate required and relevant fields.

### Teacher Management
- Add teacher records.
- Automatically generate unique teacher IDs.
- Update and delete teacher information.
- Email teacher login credentials.

### Attendance Management
- Record and store student attendance.
- View attendance for a teacher's class.
- Filter attendance by date range.
- View attendance for an individual student using the admission number.
- Allow administrators to view attendance across classes and students.

### Reporting
- Generate reports using selected criteria.
- Display attendance in a table.
- Export attendance records to Excel.
- Generate reports by date range or individual student.

### Validation and Error Handling
- Validate input while adding or editing records.
- Prevent missing or invalid entries where applicable.
- Handle runtime exceptions and display useful error messages.

## Technology Stack

- **Language:** Java
- **GUI:** Java Swing
- **Database:** MySQL
- **IDE:** NetBeans
- **Connectivity:** JDBC
- **Excel reports:** Apache POI
- **Email:** Aspose.Email
- **Additional libraries:** JCalendar and supporting Apache libraries

## Project Structure

```text
Attendance-Management-System/
├── Database/
│   └── attendanceManagement mysql
├── lib/
│   └── External JAR dependencies
├── nbproject/
│   └── NetBeans project configuration
├── src/
│   ├── attendanemanagement/
│   │   ├── AddStudent.java
│   │   ├── AddTeacher.java
│   │   ├── AttendanceManagement.java
│   │   ├── ConnectionDb.java
│   │   ├── DashboardAdmin.java
│   │   ├── DashboardTeacher.java
│   │   ├── DBInterface.java
│   │   ├── DbMethodClass.java
│   │   ├── GenerateReport.java
│   │   ├── Login.java
│   │   ├── RemoveUpdateStudent.java
│   │   ├── RemoveUpdateTeacher.java
│   │   ├── SelectUser.java
│   │   └── StudentData.java
│   └── image/
└── README.md
```

## Database Setup

1. Install MySQL Server and a MySQL client such as MySQL Workbench.
2. Create or select the database required by the application.
3. Import the database dump located at:

   ```text
   Database/attendanceManagement mysql
   ```

4. Open the database connection class and verify the server address, port, database name, username, and password.
5. Confirm that the required tables exist before running the application.

The application uses MySQL to insert, retrieve, update, and delete student, teacher, login, and attendance data.

## Running the Project

1. Install a compatible JDK.
2. Install Apache NetBeans.
3. Clone or download this repository.
4. Open the project in NetBeans.
5. Verify the external libraries in the project configuration.
6. Configure the MySQL connection.
7. Import the database dump.
8. Build and run the project.

The project was developed as a NetBeans Java desktop application and may require configuration of the external `.jar` files in the `lib` directory.

## Database Operations

The system supports the following CRUD operations:

- **Create:** Insert student and teacher records.
- **Read:** Retrieve student, teacher, login, and attendance records.
- **Update:** Modify stored student and teacher information.
- **Delete:** Remove selected records.
- **Connect:** Establish communication between Java and MySQL through JDBC.

## Programming Concepts

The project demonstrates:

- Classes and objects
- Encapsulation
- Abstraction
- Inheritance
- Polymorphism through constructor overloading
- Methods and modular programming
- Exception handling
- Database connectivity
- File handling
- Selection sort

Selection sort is used to arrange student names in ascending order in the student data table.

## Future Improvements

Potential improvements identified during client evaluation include:

- Password-change functionality for teachers and administrators.
- Batch update and delete operations.
- Subject selection and teacher-subject assignment.
- Alumni database functionality.
- Stronger password and security controls.
- Moving database credentials into environment variables or a secure configuration file.

## Project Outcomes

The implementation was evaluated against the planned requirements, including authorized login, separate dashboards, student and teacher management, automatic ID generation, attendance recording, attendance filtering, Excel report generation, and input validation.

Client feedback indicated that the interface was user-friendly and that the validation and attendance-viewing features were useful.

## Notes

- This repository contains an academic/project implementation.
- Do not commit real database credentials to GitHub.
- Review the database dump and external libraries before production deployment.
