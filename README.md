# Java JDBC CRUD Application with MySQL

## Objective
Build a Java console application that connects to a MySQL database and performs **CRUD operations** (Create, Read, Update, Delete) using **JDBC**. This project demonstrates mastery of Java database connectivity and modular code design.

## Tools & Technologies

- Java
- MySQL Server
- JDBC (MySQL Connector/J)
- Eclipse IDE

## Database Setup

1. Create Database and Table
Run the following SQL in MySQL Workbench or CLI:

```sql
CREATE DATABASE testdb;

USE testdb;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100)
);

2.JDBC Configuration

private static final String URL = "jdbc:mysql://localhost:3306/testdb";
private static final String USER = "root";
private static final String PASSWORD = "yourpassword";


## Features
- Add User: Insert new user records.
- View Users: Retrieve and display all users.
- Update User: Modify existing user details.
- Delete User: Remove user by ID.

## How to Run (Eclipse)
1. Import Project
- Open Eclipse.
- Create a new Java project named JDBC_CRUD.
- Add packages: db, model, dao, app.
2. Add JDBC Driver
- Download MySQL Connector/J.
- Right-click project > Build Path > Configure Build Path > Libraries > Add External JARs.
- Select the .jar file.
3. Run the App
- Right-click Main.java > Run As > Java Application.

## Sample Output
User added successfully.
1 Alice alice@example.com
User updated successfully.
User deleted successfully.

## Learning Outcomes
- Mastered Java-MySQL connectivity using JDBC.
- Practiced modular design with DAO and model layers.
- Applied PreparedStatement and ResultSet for secure DB operations.
- Built a portfolio-ready backend project.

## Future Enhancements
- Add CLI menu for interactive input.
- Switch to PostgreSQL with minimal changes.
- Integrate with a frontend (e.g., Angular or JavaFX).
- Add logging and exception handling layers.
