# Insurance Policy Management System

## Overview
The Insurance Policy Management System is a Java web application developed to manage insurance policy records efficiently. It allows users to add, view, update, and delete insurance policies through a simple web interface.

## Technologies Used
- Java
- Jakarta Servlets
- JSP (JavaServer Pages)
- JDBC
- MySQL
- HTML
- CSS
- Apache Tomcat 10
- Eclipse IDE

## Features
- Add new insurance policies.
- View all available policies.
- Update existing policy details.
- Delete policy records.
- Server-side input validation.
- Custom error handling.
- Responsive user interface.

## Project Structure
- `model` – Contains the Policy class.
- `dao` – Handles database operations.
- `servlet` – Processes HTTP requests.
- `jsp` – Contains the user interface pages.
- `css` – Contains application styling.

## Database Configuration
Create a MySQL database named `insurance_db` and create the `policies` table.

```sql
CREATE DATABASE insurance_db;

USE insurance_db;

CREATE TABLE policies (
    policy_id INT PRIMARY KEY AUTO_INCREMENT,
    policy_name VARCHAR(100) NOT NULL,
    policy_type VARCHAR(50) NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    premium_amount DECIMAL(10,2) NOT NULL,
    duration_years INT NOT NULL,
    start_date DATE
);
```

Set the `DB_PASSWORD` environment variable to your MySQL password before running (in Eclipse: server launch configuration, Environment tab).

## How to Run
1. Clone or download this repository.
2. Import the project into Eclipse.
3. Configure MySQL and create the database.
4. Configure Apache Tomcat 10.
5. Add the required MySQL Connector/J dependency.
6. Run the project on the Tomcat server.
7. Open the application in your browser.

## Author
Meiyappan C T