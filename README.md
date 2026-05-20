# Employee Management REST API

A beginner-friendly yet enterprise-style Spring Boot REST API project built to understand backend architecture, CRUD operations, request-response flow, and RESTful API development using Java and Spring Boot.

---

# 🚀 Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Maven
- REST APIs
- Postman

---

# 📌 Project Objective

The main goal of this project is to understand:

- Spring Boot fundamentals
- REST API development
- CRUD operations
- Layered architecture
- Request-response lifecycle
- Dependency Injection
- JSON handling
- Backend application flow

This project currently uses in-memory storage using `ArrayList` before integrating a real database.

---

# ✅ Features

- Add Employee
- Get All Employees
- Get Employee By ID
- Update Employee
- Delete Employee

---

# 👨‍💼 Employee Fields

- id
- name
- email
- department
- salary

---

# 📂 Project Structure

```bash
src/main/java
│
├── controller
│   └── EmployeeController.java
│
├── service
│   └── EmployeeService.java
│
├── model
│   └── Employee.java
│
└── EmployeeManagementApplication.java
```

---

# 🧠 Spring Boot Concepts Used

- Spring Boot
- REST APIs
- Dependency Injection
- IOC (Inversion of Control)
- Layered Architecture
- Embedded Tomcat Server
- JSON Request/Response
- CRUD Operations
- HTTP Methods
- Request Mapping

---

# 🌐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Add new employee |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |

---

# 📥 Sample JSON Request

## POST Request

```json
{
  "id": 1,
  "name": "Gopal Kute",
  "email": "gopal@gmail.com",
  "department": "Engineering",
  "salary": 75000
}
```

---

# 📤 Sample JSON Response

```json
[
  {
    "id": 1,
    "name": "Gopal Kute",
    "email": "gopal@gmail.com",
    "department": "Engineering",
    "salary": 75000
  }
]
```

---

# ▶️ Running The Project

## Clone Repository

```bash
git clone <repository-url>
```

---

## Open Project

Open the project in:

- IntelliJ IDEA
- VS Code
- Spring Tool Suite (STS)

---

## Run Application

```bash
mvn spring-boot:run
```

or run:

```bash
EmployeeManagementApplication.java
```

---

# 🌍 Server URL

```bash
http://localhost:8080
```

---

# 🧪 Testing APIs

Use:

- Postman

to test all CRUD APIs.

---

# 🔄 Backend Request Flow

```text
Client Request
      ↓
Controller Layer
      ↓
Service Layer
      ↓
ArrayList Storage
      ↓
JSON Response
```

---

# 📈 Future Improvements

Planned upgrades:

```text
ArrayList
   ↓
MySQL Database
   ↓
Spring Data JPA
   ↓
Hibernate
   ↓
JWT Authentication
   ↓
Spring Security
```

---

# 🎯 Learning Outcomes

Through this project, I learned:

- Spring Boot Basics
- REST API Development
- CRUD Operations
- Controller-Service Architecture
- Dependency Injection
- HTTP Methods
- JSON Handling
- Backend Request Flow
- Enterprise Backend Structure

---

# 👨‍💻 Author

**Gopal Kute**

Java Backend & Full Stack Learning Journey 🚀
