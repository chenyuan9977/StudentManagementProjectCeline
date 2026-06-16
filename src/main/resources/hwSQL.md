# PostgreSQL Query Practice (Aligned with Java Schema)

This repository contains SQL practice queries executed in the PostgreSQL console, fully aligned with the active JPA Entity definition (`first_name`, `last_name`, `email_id`).

## 1. Table Creation

Creating the `Department` and `Employee` tables. A foreign key is used to link employees to their respective departments, and a `salary` column is included to support the financial queries.

```sql
-- Create Department Table
CREATE TABLE Department (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Create Employee Table (Aligned with Java fields: first_name, last_name, email_id)
CREATE TABLE employee (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email_id VARCHAR(100) NOT NULL UNIQUE,
    dept_id INT REFERENCES Department(id),
    age INT NOT NULL,
    salary NUMERIC(10, 2) NOT NULL
);

-- Insert Departments
INSERT INTO Department (name) VALUES 
('Engineering'),
('Marketing'),
('Finance'),
('HR');

-- Insert Employees
INSERT INTO employee (first_name, last_name, email_id, dept_id, age, salary) VALUES 
('Alice', 'Smith', 'alice@gmail.com', 1, 28, 95000.00),
('Bob', 'Jones', 'bob@gmail.com', 1, 35, 105000.00),
('Charlie', 'Brown', 'charlie@gmail.com', 2, 42, 75000.00),
('Diana', 'Prince', 'diana@gmail.com', 3, 31, 120000.00),
('Evan', 'Wright', 'evan@gmail.com', 2, 29, 82000.00),
('Fiona', 'Gallagher', 'fiona@gmail.com', 4, 30, 65000.00),
('George', 'Clark', 'george@gmail.com', 1, 38, 105000.00);

SELECT CONCAT(first_name, ' ', last_name) AS name, age 
FROM employee;

SELECT * FROM employee 
WHERE age > 30;

SELECT * FROM employee 
WHERE salary > 80000;

SELECT * FROM employee 
ORDER BY age ASC;

SELECT * FROM employee 
ORDER BY salary DESC 
LIMIT 3;

SELECT COUNT(*) AS total_employees 
FROM employee;

SELECT AVG(salary) AS average_salary 
FROM employee;

SELECT CONCAT(e.first_name, ' ', e.last_name) AS employee_name, d.name AS department_name
FROM employee e
INNER JOIN Department d ON e.dept_id = d.id;
