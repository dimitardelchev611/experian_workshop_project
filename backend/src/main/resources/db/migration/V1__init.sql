CREATE TABLE customer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255),
    balance DECIMAL(15,2) DEFAULT 0.00
);
