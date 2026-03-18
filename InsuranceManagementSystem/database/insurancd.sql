CREATE DATABASE insurance_db;
USE insurance_db;

CREATE TABLE customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(15)
);

CREATE TABLE policies (
    id INT PRIMARY KEY AUTO_INCREMENT,
    policy_name VARCHAR(100),
    premium DOUBLE,
    duration INT
);

CREATE TABLE claims (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    policy_id INT,
    claim_amount DOUBLE,
    status VARCHAR(50),
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    FOREIGN KEY (policy_id) REFERENCES policies(id)
);