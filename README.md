# Employee Management REST API

A backend service built with **Spring Boot** that enables full Employee CRUD (Create, Read, Update, Delete) operations. This project demonstrates clean RESTful API design, layered architecture, service abstraction, and seamless database integration using JPA.

This project can serve as a foundation for HR systems, employee directory dashboards, or enterprise internal tooling.

---

## ✅ Features

* Add, update, delete, and retrieve employees
* Auto‑generated **unique employee code** using UUID
* Clean separation of concerns:

  * **Controller** → API Endpoints
  * **Service** → Business Logic
  * **Repository** → Database Operations
* Uses **MariaDB** / **MySQL** with automatic schema update
* Custom exception handling for missing employees

---

## 🧱 Tech Stack

| Layer      | Technology                            |
| ---------- | ------------------------------------- |
| Language   | Java 8+                              |
| Framework  | Spring Boot (Web, JPA)    |
| Database   | MariaDB (configurable to MySQL or H2) |
| ORM        | Hibernate                             |
| Build Tool | Maven                                 |

---

## 📦 Project Structure

```
src/main/java/com/example/demo/
│
├── controller/
│   └── EmployeeController.java     # REST API entrypoints
│
├── service/
│   └── EmployeeService.java        # Business logic + UUID assignment
│
├── repo/
│   └── EmployeeRepo.java           # JPA Repository interface
│
├── model/
│   └── Employee.java               # Employee Entity
│
└── exception/
    └── UserNotFoundException.java  # Custom error for missing employees
```

---

## 🔌 REST Endpoints

| Method | Endpoint                | Description                   |
| ------ | ----------------------- | ----------------------------- |
| GET    | `/employee/all`         | Retrieve all employees        |
| GET    | `/employee/find/{id}`   | Retrieve employee by ID       |
| POST   | `/employee/add`         | Create a new employee record  |
| PUT    | `/employee/update`      | Update existing employee data |
| DELETE | `/employee/delete/{id}` | Delete employee by ID         |

---

## 🗄️ Database Configuration (`application.properties`)

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/employeeManager
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

You may switch to **H2** in-memory DB for quick testing.

---

## ▶️ How to Run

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
