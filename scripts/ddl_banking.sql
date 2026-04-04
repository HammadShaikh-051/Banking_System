CREATE DATABASE bankingSystem;

USE bankingSystem;

CREATE TABLE Accounts (
    accountNumber BIGINT PRIMARY KEY,
    fullName VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    balance DECIMAL(10,2) NOT NULL,
    securityPin CHAR(4) NOT NULL
);

CREATE TABLE Users (
    fullName VARCHAR(255) NOT NULL,
    email VARCHAR(255) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);