CREATE DATABASE companyDB;
SHOW DATABASES;
USE companyDB;

CREATE TABLE emp (
    empid INT PRIMARY KEY,
    name VARCHAR(50),
    salary DOUBLE
);
INSERT INTO emp VALUES
(1, 'John', 45000),
(2, 'Mary', 52000),
(3, 'Alex', 61000);
INSERT INTO emp VALUES
(2, 'Mary', 52000),
(3, 'Alex', 61000);
INSERT INTO emp (empid, name, salary)
VALUES (1, 'John', 45000), (2, 'Mary', 52000), (3, 'Alex', 61000)
ON DUPLICATE KEY UPDATE
name = VALUES(name),
salary = VALUES(salary);
SELECT * FROM emp;
