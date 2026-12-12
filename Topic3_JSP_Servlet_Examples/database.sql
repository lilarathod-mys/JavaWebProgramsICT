-- Topic 3 - JSP & Servlet examples
-- Run this in MySQL (adjust DB/user/password as needed)

CREATE DATABASE IF NOT EXISTS ict_jsp_servlet;
USE ict_jsp_servlet;

CREATE TABLE IF NOT EXISTS students (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL,
  course VARCHAR(100) NOT NULL
);

INSERT INTO students (name, email, course) VALUES
('Arjun Kumar', 'arjun@example.com', 'Java'),
('Priya Sharma', 'priya@example.com', 'Web Development');
