# 🚀 Employee Management System

A secure and production-style **Employee Management System REST API** built using **Spring Boot 3**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**.

The application allows users to register, log in using JWT authentication, and securely perform Employee CRUD operations with pagination, sorting, searching, validation, and exception handling.

---

## 📌 Features

### Authentication

- User Registration
- User Login
- JWT Token Generation
- JWT Authentication
- BCrypt Password Encryption
- Role-based User Structure
- Stateless Authentication

### Employee Management

- Create Employee
- Update Employee
- Delete Employee
- Get Employee by ID
- Get All Employees
- Search Employees by Name
- Search Employees by Department
- Pagination
- Sorting

### Validation

- Request Validation
- Global Exception Handling
- Proper HTTP Status Codes
- Custom Error Responses

### Database

- Spring Data JPA
- Hibernate ORM
- MySQL Database
- Automatic Table Creation

### Testing

- JUnit 5
- Mockito
- Spring Data JPA Test
- H2 Database for Unit Testing

---

# 🛠 Tech Stack

| Technology      |   Version   |
|-----------------|-------------|
|   Java          |     17      |
| Spring Boot     |   3.2.5     |
| Spring Security |   Latest    |
| Spring Data JPA |   Latest    |
| Hibernate       |   Latest    |
| JWT (JJWT)      |   0.12.5    |
| MySQL           |     8       |
| Maven           |    3.8+     |
| JUnit 5         |   Latest    |
| Mockito         |   Latest    |
| Postman         | API Testing |

---

# 📂 Project Structure

```
Employee-Management-System
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── config
│   │   │   ├── controller
│   │   │   ├── dto
│   │   │   ├── entity
│   │   │   ├── exception
│   │   │   ├── repository
│   │   │   ├── security
│   │   │   ├── service
│   │   │   └── EmployeeManagementApplication.java
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │       └── static
│   │
│   └── test
│       ├── repository
│       └── service
│
├── postman_collection.json
├── pom.xml
└── README.md
```

---

# ⚙️ Prerequisites

Install the following software before running the project.

- Java 17
- Maven
- MySQL 8
- Git
- Postman
- IntelliJ IDEA / Eclipse / STS

---

# 📥 Clone the Project

```bash
git clone https://github.com/rushiwakode/employee-management-system.git

cd employee-management-system
```

---

# ⚙️ Configure Database

Update the **application.properties**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management_db?createDatabaseIfNotExist=true

spring.datasource.username=root

spring.datasource.password=root
```

---

# 🔐 Configure JWT

```properties
app.jwt.secret=YOUR_SECRET_KEY

app.jwt.expiration-ms=86400000
```

Generate a secret key:

```bash
openssl rand -base64 32
```

---

# ▶️ Run the Project

Build Project

```bash
mvn clean install
```

Run

```bash
mvn spring-boot:run
```

Application runs at

```
http://localhost:8080
```

---

# 🧪 Run Unit Tests

```bash
mvn test
```

Tests use H2 Database.

---

# 🔑 Authentication API

## Register

POST

```
/api/auth/register
```

Request

```json
{
  "username":"john",
  "email":"john@gmail.com",
  "password":"password123"
}
```

---

## Login

POST

```
/api/auth/login
```

Request

```json
{
  "username":"john",
  "password":"password123"
}
```

Response

```json
{
    "token":"JWT_TOKEN",
    "type":"Bearer",
    "id":1,
    "username":"john",
    "email":"john@gmail.com",
    "role":"ROLE_USER"
}
```

Use Token

```
Authorization

Bearer JWT_TOKEN
```

---

# 👨‍💼 Employee APIs

## Create Employee

POST

```
/api/employees
```

## Get Employee

GET

```
/api/employees/{id}
```

## Get All Employees

GET

```
/api/employees
```

Example

```
?page=0

&size=10

&sortBy=id

&direction=asc
```

---

## Search by Name

GET

```
/api/employees/search/name
```

---

## Search by Department

GET

```
/api/employees/search/department
```

---

## Update Employee

PUT

```
/api/employees/{id}
```

---

## Delete Employee

DELETE

```
/api/employees/{id}
```

---

# 📋 Sample Employee JSON

```json
{
  "name":"Alice Smith",
  "email":"alice@gmail.com",
  "department":"Engineering",
  "position":"Backend Developer",
  "salary":80000,
  "dateOfJoining":"2022-01-15"
}
```

---

# 🔍 Validation Used

- @NotBlank
- @Email
- @Positive
- @NotNull
- @Size
- Bean Validation

---

# 🚨 Exception Handling

Global Exception Handler handles

- Resource Not Found
- Validation Errors
- Authentication Errors
- Duplicate Email
- Invalid Credentials
- Internal Server Errors

---

# 🔒 Security

- Spring Security
- JWT Authentication
- BCrypt Password Encoder
- Stateless Sessions
- Custom Authentication Filter
- Unauthorized Access Handler

---

# 📄 Pagination Example

```
GET

/api/employees?page=0&size=10&sortBy=name&direction=asc
```

---

# 🧪 Testing

Repository Tests

- Employee Repository

Service Tests

- Employee Service
- Auth Service

Frameworks

- JUnit 5
- Mockito
- AssertJ

---

# 📮 Postman Collection

Import

```
postman_collection.json
```

Workflow

```
Register

↓

Login

↓

Copy JWT

↓

Authorize

↓

Employee APIs
```

---

# 🏗 Architecture

```
Client

↓

Controller

↓

Service

↓

Repository

↓

MySQL Database
```

Security Flow

```
Client

↓

JWT Filter

↓

Authentication

↓

Controller

↓

Database
```

---

# 🚀 Future Enhancements

- Swagger/OpenAPI Documentation
- Docker Support
- Refresh Token
- Role-Based Authorization
- Admin Dashboard
- Email Verification
- Password Reset
- File Upload
- Redis Cache
- CI/CD Pipeline
- AWS Deployment

---

# 💻 Interview Highlights

✔ Layered Architecture

✔ DTO Pattern

✔ JWT Authentication

✔ Spring Security

✔ BCrypt Password Encryption

✔ Global Exception Handling

✔ Bean Validation

✔ Pagination

✔ Sorting

✔ Search API

✔ Repository Pattern

✔ Service Layer

✔ Unit Testing

✔ H2 Testing

✔ MySQL Integration

---

# 👨‍💻 Author

**Rhushikesh Datta Kale**

Java Full Stack Developer

### Skills

- Java
- Spring Boot
- Spring Security
- Hibernate
- MySQL
- REST API
- JWT
- React.js
- HTML
- CSS
- JavaScript

GitHub

https://github.com/Rushikale9898

LinkedIn

https://linkedin.com/in/rhushikesh-kale

---
