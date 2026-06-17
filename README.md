# Smart Banking Management System

## Project Overview

Smart Banking Management System is a backend application developed using Java Spring Boot and MySQL. The project simulates core banking operations such as customer registration, login, account management, balance enquiry, deposit, withdrawal, fund transfer, and mini statement generation.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
  
## Features
------------------
### User Management
- User Registration
- User Login

### Account Management
- Create Account
- View Balance

### Transaction Management
- Deposit Money
- Withdraw Money
- Fund Transfer
- Mini Statement

### Validation
- Minimum Balance Validation

---

## Database Tables
------------------
### Users
- id
- name
- email
- password
- mobile

### Accounts
- id
- accountNumber
- accountType
- balance
- status

### Transactions
- id
- accountId
- type
- amount

---

## API Endpoints
----------------
### Login
POST
/users/login

### Create Account
POST
/accounts/create

### View Balance
GET
/accounts/balance/{id}

### Deposit
POST
/accounts/deposit/{id}/{amount}

### Withdraw
POST
/accounts/withdraw/{id}/{amount}

### Transfer
POST
/accounts/transfer/{fromId}/{toId}/{amount}

### Mini Statement
GET
/transactions/mini-statement/{accountId}

---

## How To Run
--------------
### Clone Repository
git clone <repository-url>

### Configure Database
Create MySQL database:

1) banking_system

2) Update application.properties:

3) spring.datasource.url=jdbc:mysql://localhost:3306/banking_system

4) spring.datasource.username=root

5) spring.datasource.password=YOUR_PASSWORD

### Run Application

mvn spring-boot:run

### Test APIs

Use Postman to test APIs.

---

## Future Enhancements
-----------------------
- JWT Authentication
- Spring Security
- Password Encryption (BCrypt)
- Swagger Documentation
- Exception Handling
- Loan Management
- Fixed Deposit Module
- Admin Dashboard

---

## Author
----------
## M.PRAVEEN
BE Electronics and Communication Engineering
