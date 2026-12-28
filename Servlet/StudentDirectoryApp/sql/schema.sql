CREATE DATABASE IF NOT EXISTS college_db;
USE college_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL
);

INSERT INTO students (name, email, course) VALUES
('Aarav Sharma', 'aarav@example.com', 'Computer Science'),
('Priya Patel', 'priya@example.com', 'Information Technology'),
('Rohan Verma', 'rohan@example.com', 'Data Science'),
('Ananya O''Connor', 'ananya@example.com', 'Computer Science');