# Employee Management API

A RESTful backend application built using **Java 17, Spring Boot, Spring Security, and PostgreSQL**.

This project demonstrates layered backend architecture, employee management, role-based authorization, request validation, pagination, sorting, filtering, searching, and centralized exception handling.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Spring Security | Authentication and authorization |
| BCrypt | Password hashing |
| Jakarta Validation | Request validation |
| Maven | Dependency and build management |

## Features

- Employee CRUD operations.
- DTO-based request and response handling.
- Partial updates for employee department and salary.
- Pagination and sorting.
- Department-based filtering.
- Employee search by keyword.
- Request validation.
- Centralized exception handling.
- Custom employee-not-found exception.
- HTTP Basic Authentication.
- Role-based authorization.
- BCrypt password encoding.
- Environment-based application configuration.
- Externalized database credentials.

## Application Architecture

The application follows a layered architecture:

```text
Client
  |
  v
Controller Layer
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
PostgreSQL Database
```

### Package Structure

```text
com.zik.employeemanagement
|
|-- config
|   |-- SecurityConfig.java
|
|-- controller
|   |-- EmployeeController.java
|   |-- PublicController.java
|
|-- dto
|   |-- CreateEmployeeRequest.java
|   |-- EmployeeResponse.java
|   |-- UpdateEmployeeRequest.java
|   |-- UpdateEmployeeDepartmentRequest.java
|   |-- UpdateEmployeeSalaryRequest.java
|
|-- exception
|   |-- EmployeeNotFoundException.java
|   |-- ErrorResponse.java
|   |-- GlobalExceptionHandler.java
|
|-- model
|   |-- Employee.java
|
|-- repository
|   |-- EmployeeRepository.java
|
|-- service
|   |-- EmployeeService.java
```

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/public/health` | Public health check |
| GET | `/api/employees` | Retrieve all employees |
| GET | `/api/employees/{id}` | Retrieve employee by ID |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| PATCH | `/api/employees/{id}/department` | Update department |
| PATCH | `/api/employees/{id}/salary` | Update salary |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/{id}/salary` | Retrieve employee salary |
| GET | `/api/employees/page` | Retrieve paginated employees |
| GET | `/api/employees/filter` | Filter employees by department |
| GET | `/api/employees/search` | Search employees by keyword |

### Pagination and Sorting

Example:

```http
GET /api/employees/page?page=0&size=10&sortBy=name&direction=asc
```

Default parameters:

| Parameter | Default |
|---|---|
| page | 0 |
| size | 10 |
| sortBy | id |
| direction | asc |

### Filtering

```http
GET /api/employees/filter?department=ENGINEERING
```

Supports pagination and sorting parameters as well.

### Searching

```http
GET /api/employees/search?keyword=zik
```

Supports pagination and sorting parameters as well.

## Security and Authorization

The application currently uses Spring Security with HTTP Basic Authentication and BCrypt password encoding.

### Roles

| Role | Permissions |
|---|---|
| ADMIN | Employee deletion, salary updates, and administrative access |
| HR | Employee creation, listing, and department updates |
| EMPLOYEE | Authenticated access to endpoints permitted by the security configuration |

### Security Rules

- `/api/public/**` is publicly accessible.
- Employee creation requires ADMIN or HR.
- Employee listing requires ADMIN or HR.
- Department updates require ADMIN or HR.
- Salary updates require ADMIN.
- Employee deletion requires ADMIN.
- Salary retrieval requires ADMIN.
- Other authenticated endpoints require authentication.

**Note:** The current in-memory user accounts are intended for development and learning, not production identity management.

## Validation and Exception Handling

- Jakarta Validation for incoming request data.
- Positive salary validation.
- Non-blank department validation.
- Custom employee-not-found exception.
- Centralized exception handling using `@ControllerAdvice`.
- Structured error responses.

## Database Configuration

The application uses PostgreSQL.

Create the database:

```sql
CREATE DATABASE employee_management;
```

Configure the database password using an environment variable:

```bash
export DB_PASSWORD=your_database_password
```

Database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_management
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
```

Hibernate schema generation is disabled using `ddl-auto=none`. Ensure the required database schema exists before starting the application.

## Running Locally

### Prerequisites

- Java 17 or later
- PostgreSQL
- Git

### Clone the repository

```bash
git clone https://github.com/mohammed-zikrulla/employee-management-api.git

cd employee-management-api
```

### Run with the development profile

```bash
export DB_PASSWORD=your_database_password

./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Development server:

```text
http://localhost:8081
```

Default server port: `8080`.

## Configuration Profiles

| File | Purpose |
|---|---|
| `application.properties` | Common application configuration |
| `application-dev.properties` | Development configuration |
| `application-prod.properties` | Production-specific configuration |

## Future Improvements

- JWT-based authentication.
- Persistent user management.
- Automated unit and integration testing.
- OpenAPI/Swagger documentation.
- Docker containerization.
- CI/CD pipeline.
- Production deployment.

## Author

**Mohammed Zikrulla**

GitHub: [mohammed-zikrulla](https://github.com/mohammed-zikrulla)

---

This project is part of my hands-on journey into Java backend engineering, Spring Boot, and enterprise application development.