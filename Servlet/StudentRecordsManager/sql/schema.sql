CREATE DATABASE IF NOT EXISTS college_admin_db;
USE college_admin_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL
);

INSERT INTO students (full_name, email, age, course) VALUES
('Aarav Sharma', 'aarav@example.com', 20, 'Computer Science'),
('Priya Patel', 'priya@example.com', 21, 'Information Technology'),
('Rohan Verma', 'rohan@example.com', 22, 'Data Science'),
('Ananya O''Connor', 'ananya@example.com', 19, 'Computer Science');