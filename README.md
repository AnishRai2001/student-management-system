# Student Management System

REST API built with Spring Boot, Spring Data JPA, Hibernate and Spring Security (JWT) for managing students, courses and enrollments.

---

## Features

### Admin Features
- Admin Login
- Create, Update and Delete Students
- Create, Update and Delete Courses
- Assign Courses to Students

### Student Features
- Login using Student Code and Date of Birth
- View Profile
- Update Profile
- View Enrolled Courses
- Search Courses by Name
- Search Courses by Topic
- Leave Course

### Security
- JWT Authentication
- Role-Based Access Control

---

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- H2 Database
- JWT
- Swagger/OpenAPI
- Maven
- JUnit 5
- Mockito

---

## Requirements

- Java 21
- Maven 3.8+

---

## How to Run

### Clone Repository

```bash
git clone https://github.com/AnishRai2001/student-management-system.git
cd student-management-system
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

---

## Default Admin Credentials

| Field | Value |
|---------|---------|
| Username | admin |
| Password | admin123 |

---

## Swagger UI

```text
http://localhost:8080/swagger-ui.html
```

---

## H2 Console

```text
http://localhost:8080/h2-console
```

| Property | Value |
|-----------|-----------|
| JDBC URL | jdbc:h2:mem:studentmanagementdb |
| Username | sa |
| Password | (blank) |

---

## Authentication

### Admin Login

```http
POST /api/auth/admin/login
```

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Student Login

```http
POST /api/auth/student/login
```

```json
{
  "stuCode": "STU001",
  "dob": "2001-05-20"
}
```

Use the returned JWT token:

```http
Authorization: Bearer <jwt-token>
```

---

## Validation

The application uses:

- @NotBlank
- @Email
- @Pattern
- @Size

---

## Testing

```bash
mvn test
```

Includes:
- Service Layer Unit Tests
- MockMvc Controller Tests

---

## Postman Collection

Import:

```text
Student-Management-System.postman_collection.json
```

to test all APIs.