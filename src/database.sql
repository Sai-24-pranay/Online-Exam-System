CREATE DATABASE online_exam;

USE online_exam;

CREATE TABLE users (
 id INT PRIMARY KEY AUTO_INCREMENT,
 username VARCHAR(50),
 password VARCHAR(50)
);

INSERT INTO users(username,password)
VALUES ('student','1234');