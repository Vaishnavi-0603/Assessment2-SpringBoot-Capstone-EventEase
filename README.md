# EventEase – Event Management System

`EventEase` is a Spring Boot application designed to manage **Users**, **Events**, and **Registrations** for a Capstone evaluation. 

## 🛠️ Technology Stack
* **Java**: JDK 17
* **Framework**: Spring Boot 3.5.14
* **Database**: PostgreSQL (connected on port 5432)
* **ORM**: Spring Data JPA + Hibernate
* **Dependency Management**: Maven (using Maven Wrapper)
* **Boilerplate Reduction**: Project Lombok
* **API Validation**: Hibernate Validator (Spring Boot Starter Validation)

---

## 🚀 Getting Started

### 1. Database Configuration
The project is configured to connect to PostgreSQL with the following settings in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=user123
spring.jpa.hibernate.ddl-auto=update
```
Hibernate is configured to dynamically initialize the database schema (`ddl-auto=update`).

### 2. Running the Application
Run the application using the Maven Wrapper from the project root directory:
```bash
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.11"; .\mvnw spring-boot:run
```
*Note: The application is configured to run on port **8081** to avoid conflict with other services running on port 8080.*

---

## 🎮 REST API Reference

### 1. Create a User
* **Endpoint**: `POST /api/users`
* **Content-Type**: `application/json`
* **Request Payload**:
  ```json
  {
    "name": "Alice Smith",
    "email": "alice@example.com"
  }
  ```
* **Response (201 Created)**:
  ```json
  {
    "id": 1,
    "name": "Alice Smith",
    "email": "alice@example.com"
  }
  ```

---

### 2. Create an Event
* **Endpoint**: `POST /api/events`
* **Content-Type**: `application/json`
* **Request Payload**:
  ```json
  {
    "title": "Spring Boot Workshop",
    "description": "Hands-on Spring Boot training",
    "date": "2025-08-30",
    "location": "Chennai"
  }
  ```
* **Response (201 Created)**:
  ```json
  {
    "id": 1,
    "title": "Spring Boot Workshop",
    "description": "Hands-on Spring Boot training",
    "date": "2025-08-30",
    "location": "Chennai"
  }
  ```

---

### 3. Register a User to an Event
* **Endpoint**: `POST /api/registrations`
* **Content-Type**: `application/json`
* **Request Payload**:
  ```json
  {
    "userId": 1,
    "eventId": 1
  }
  ```
* **Response (201 Created)**:
  ```json
  {
    "id": 1,
    "user": {
      "id": 1,
      "name": "Alice Smith",
      "email": "alice@example.com"
    },
    "event": {
      "id": 1,
      "title": "Spring Boot Workshop",
      "description": "Hands-on Spring Boot training",
      "date": "2025-08-30",
      "location": "Chennai"
    },
    "registrationDate": "2026-06-18"
  }
  ```

---

### 4. View All Registrations for a Specific Event
* **Endpoint**: `GET /api/registrations/event/{eventId}`
* **Response (200 OK)**:
  ```json
  [
    {
      "id": 1,
      "user": {
        "id": 1,
        "name": "Alice Smith",
        "email": "alice@example.com"
      },
      "event": {
        "id": 1,
        "title": "Spring Boot Workshop",
        "description": "Hands-on Spring Boot training",
        "date": "2025-08-30",
        "location": "Chennai"
      },
      "registrationDate": "2026-06-18"
    }
  ]
  ```

---

### 5. Exception Handling & Input Validation (Example)
* **Endpoint**: `POST /api/events` (with empty title and short description)
* **Request Payload**:
  ```json
  {
    "title": "",
    "description": "Short",
    "date": "2025-08-30",
    "location": "Chennai"
  }
  ```
* **Response (400 Bad Request)**:
  ```json
  {
    "validationErrors": {
      "description": "Description must be between 10 and 500 characters",
      "title": "Title is required"
    },
    "error": "Validation Failed",
    "timestamp": "2026-06-18T21:44:38.194347",
    "status": 400
  }
  ```

---

## 🔍 Bug Fixes in `EventServiceImpl` (Justifications)

1. **Missing Bean Registration**: Added `@Service` annotation to `EventServiceImpl` so Spring registers it automatically as a bean.
2. **Dependency Injection Pattern**: Changed from `@Autowired` on private field (field injection) to public constructor injection for better testability and field immutability.
3. **Invalid Logic Check**: Fixed title validation from `event.getTitle().length() < 0` (which is never true) to checking if title is null or blank (`event.getTitle() == null || event.getTitle().trim().isEmpty()`).
4. **Strong Typing Exceptions**: Replaced generic `RuntimeException` with `IllegalArgumentException` which is standard for validation failures and intercepted cleanly by the `@RestControllerAdvice` global exception handler.
