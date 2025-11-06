# Employee Management REST API

A backend service built with **Spring Boot** that enables full Employee CRUD (Create, Read, Update, Delete) operations. This project demonstrates clean RESTful API design, layered architecture, service abstraction, and seamless database integration using JPA.

---

## 🧩 Validation & Data Integrity

This project enforces data correctness using `javax.validation` annotations. Any invalid input triggers clean JSON error messages handled globally.

Example Employee field validation:

```java
@NotBlank(message = "Name cannot be empty")
@Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
private String name;

@NotBlank(message = "Email cannot be empty")
@Email(message = "Please enter a valid email address")
private String email;
```

### Global Exception Handling

All validation and runtime exceptions are centralized using `@RestControllerAdvice`, producing clear and consistent error responses.

---

## 📘 Swagger API Documentation

This project includes **Swagger UI (OpenAPI)** for interactive API testing.

### Access Swagger UI

```
http://localhost:8080/swagger-ui.html
```

### API Metadata Configured in `OpenApiConfig`

* API Title
* Description
* Version
* Developer Contact

---

## 🛠️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/springboot-crud-app.git
cd springboot-crud-app
```

### 2. Configure Database

Ensure MariaDB/MySQL is running. Create the database:

```sql
CREATE DATABASE employeeManager;
```

### 3. Run the application

```bash
mvn spring-boot:run
```

### 4. Test with Postman / Browser

```
GET http://localhost:8080/employee/all
```

---

## 🤝 Contribution

Feel free to fork, modify, or improve. PRs are welcome.

---

**Built with ❤️ using Spring Boot**
