# Riverside Public Library Management System

A Java Swing desktop application developed for managing the day-to-day operations of a public library. Built as part of the Software Application Development unit (H7E1) at Java Institute for Advanced Technology.

## Overview

The Riverside Public Library Management System is a staff-operated desktop application that digitalises library operations including book catalog management, member registration, book issuing and returning, overdue fine calculation and collection, and report generation.

## Features

- Staff login with authentication
- Dashboard with live statistics and recent loans
- Book catalog management with barcode generation (RPL-XXXXX format)
- Author, category, and publisher management
- Member registration with block/unblock functionality
- Book issuing with 14-day loan period
- Book return with automatic overdue fine calculation (Rs. 10/day)
- Fine collection management
- Staff account management
- 5 exportable Jasper Reports (PDF/Excel)
- Database backup and restore
- Application logging with Log4j 2.23.1
- Unit testing with JUnit 5

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java |
| GUI Framework | Java Swing (NetBeans GUI Builder) |
| IDE | NetBeans |
| Database | MySQL 8.0 |
| Connectivity | JDBC |
| Reporting | Jasper Reports 6.21.3 |
| Look & Feel | FlatLaf Light |
| Logging | Log4j 2.23.1 |
| Testing | JUnit 5 |

## Database

- Database name: `library_management_system`
- 10 tables: status, authors, categories, publishers, books, members, staff, loans, fines, reservations

## Project Structure

Library_System/

src/
gui/        → JFrames (Login, Home, Add dialogs)
panels/     → JPanels (functional modules)
reports/    → Jasper report files (.jasper)
lib/          → External JAR dependencies
nbproject/    → NetBeans project configuration

## Setup Instructions

1. Install Java JDK 11 or above
2. Install MySQL 8.0
3. Create the database using the provided SQL script
4. Open the project in NetBeans
5. Update the database credentials in the source code if needed:
URL: jdbc:mysql://localhost:3306/library_management_system

Username: root
6. Clean and Build the project
7. Run `gui.Login` as the main class

## Running the Executable
cd dist/

java -jar Library_System.jar

The `lib/` folder must remain in the same directory as the JAR file.

## Default Login
Username: shehani
Password: 12345

## Reports

Reports are generated using Jasper Reports 6.21.3 and can be exported to PDF or Excel from the JasperViewer toolbar. Available reports:

- Members Report
- Books Report
- Publishers Report
- Staff Report
- Fines Collection Report

## Business Rules

- Loan period: 14 days
- Overdue fine: Rs. 10.00 per day
- Barcode format: RPL-XXXXX
- Members must be Active status to borrow books
- Books must be Available status to be issued

## Author

Shehani Kavindi
Java Institute for Advanced Technology
Unit: H7E1 — Software Application Development
