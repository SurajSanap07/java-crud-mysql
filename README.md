  Java JDBC CRUD Operations (Employee Database)

This project is a simple **Java console application** demonstrating **CRUD operations** (Create, Read, Update, Delete) on an `employees` table in a MySQL database using **JDBC**.

# Features
- Create (Insert) new employee records
- Read (View) all employees
- Update existing employee details
- Delete employee records
- MySQL database connectivity using JDBC

## Database Setup
1. Open MySQL and run:
```sql
CREATE DATABASE employeedb;
USE employeedb;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    department VARCHAR(50),
    joined_on DATE DEFAULT (CURRENT_DATE)
);
