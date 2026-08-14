# Employee Management System

REST API backend for managing employees and departments, built with Spring Boot.

## Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Swagger (API documentation)

## Features
- Full CRUD operations for Employees and Departments
- One-to-Many relationship between Department and Employee
- Input validation
- Layered architecture (Controller → Service → Repository)

## How to Run
1. Clone the repository
2. Create a MySQL database named `employeemanagement`
3. Copy `application.properties.example` to `application.properties` and fill in your database credentials
4. Run the application (`EmployeeManagementSystemApplication.java` or via `mvn spring-boot:run`)
5. API available at `http://localhost:8080`
6. Swagger UI available at `http://localhost:8080/swagger-ui/index.html`

## Frontend
Companion React frontend available at: [employee-management-frontend](https://github.com/david-bajkic/employee-management-frontend)