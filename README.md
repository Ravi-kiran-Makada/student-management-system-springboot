# Student Management System - Spring Boot

## Project Overview

A RESTful Student Management System built using Spring Boot, Spring Data JPA, Hibernate, and MySQL. The application provides CRUD (Create, Read, Update, Delete) operations for managing student records through REST APIs. All endpoints were tested using Postman.

## Features

* Create a new student record
* Retrieve all students
* Retrieve a student by ID
* Update student information
* Delete student records
* MySQL database integration
* RESTful API design
* Layered Architecture (Controller-Service-Repository)
* API testing using Postman

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Postman

## Project Structure

```text
Controller Layer
      ↓
Service Layer
      ↓
Repository Layer
      ↓
MySQL Database
```

## API Endpoints

| Method | Endpoint             | Description       |
| ------ | -------------------- | ----------------- |
| POST   | `/api/students`      | Create Student    |
| GET    | `/api/students`      | Get All Students  |
| GET    | `/api/students/{id}` | Get Student By ID |
| PUT    | `/api/students/{id}` | Update Student    |
| DELETE | `/api/students/{id}` | Delete Student    |

## Database Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_mgmt
spring.datasource.username=root
spring.datasource.password=your_password
```

## Sample Request Body

```json
{
  "firstName": "Ravi",
  "lastName": "Kiran",
  "email": "ravi@example.com"
}
```

## Testing

All REST API endpoints were tested using Postman to verify CRUD functionality and database operations.

## Learning Outcomes

* Spring Boot fundamentals
* REST API development
* Spring Data JPA
* Hibernate ORM
* MySQL database integration
* Layered Architecture
* Maven dependency management
* API testing using Postman

## Future Enhancements

* Bean Validation
* Global Exception Handling
* Pagination and Sorting
* Swagger/OpenAPI Documentation
* Spring Security with JWT Authentication
* Docker Containerization

```
```
