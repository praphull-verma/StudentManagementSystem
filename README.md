# Student Management System

A RESTful Student Management System built with **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL**. The application provides CRUD operations for managing student records while following a clean layered architecture.

## Features

- Create a new student
- Retrieve a student by ID
- Retrieve all students
- Update student details
- Delete a student
- DTO-based request and response models
- Layered architecture (Controller → Service → Repository)
- Automatic timestamp management (`createdAt` and `updatedAt`)

## Tech Stack

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- MySQL
- Maven

## Project Structure

```
src
├── controller
│   └── StudentController
├── service
│   └── StudentService
├── repository
│   └── StudentRepository
├── entity
│   └── Student
├── dto
│   ├── StudentRequestDto
│   ├── StudentResponseDto
│   ├── UpdateStudentRequestDto
│   └── UpdateStudentResponseDto
└── StudentManagementApplication
```

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/student` | Create a new student |
| GET | `/student` | Retrieve all students |
| GET | `/student/{id}` | Retrieve a student by ID |
| PUT | `/student/{id}` | Update an existing student |
| DELETE | `/student/{id}` | Delete a student |

## Student Entity

```text
Student
├── id
├── name
├── email
├── rollNo
├── subject
├── createdAt
└── updatedAt
```

## Getting Started

### Prerequisites

- Java 21 or later
- Maven
- MySQL

### Clone the Repository

```bash
git clone https://github.com/praphull-verma/StudentManagementSystem.git
cd StudentManagementSystem
```

### Configure Database

Update the database configuration in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run the Application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

The application will start at:

```
http://localhost:8080
```

## Example Request

### Create Student

**POST** `/student`

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "rollNo": 101,
  "subject": "Computer Engineering"
}
```

### Example Response

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "rollNo": 101,
  "createdAt": "2026-07-11T14:25:10",
  "updatedAt": "2026-07-11T14:25:10"
}
```

## Architecture

```
Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
MySQL Database
```

## Future Improvements

- Bean Validation
- Global Exception Handling
- Soft Delete
- Pagination & Sorting
- Search by Name and Email
- Swagger / OpenAPI Documentation
- Unit Testing with JUnit & Mockito
- Spring Security with JWT Authentication
- Docker Support

## Author

**Praphull Kumar**

GitHub: https://github.com/praphull-verma

---

If you found this project useful, consider giving it a ⭐ on GitHub.
