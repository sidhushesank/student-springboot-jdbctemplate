# Student Management System – Spring Boot JdbcTemplate Architecture

## 📌 Project Overview

This project is a **Spring Boot CRUD application** built using **JdbcTemplate** instead of JPA/Hibernate.
The goal was to implement a **clean layered architecture** where each layer has a clear responsibility:

Controller → Service → Repository → Database

The project demonstrates how to interact with a **MySQL database using JdbcTemplate**, externalize SQL queries in `application.properties`, and structure the project using a **professional Spring Boot architecture**.

---

# 🎯 Mentor Assignment / Problem Statement

The mentor required the following:

1. Implement a **Spring Boot CRUD application** using **JdbcTemplate**.
2. Follow **layered architecture**:

   * Controllers
   * Services
   * Repositories
   * Entities
3. The **Controller should only handle HTTP requests** and must not access the database directly.
4. The **Service layer should contain business logic**.
5. The **Repository layer should interact with the database using JdbcTemplate**.
6. **SQL queries should not be hardcoded in Java files**.
7. All SQL queries must be stored in **`application.properties`**.
8. Inject SQL queries into the repository using configuration techniques.
9. Implement **GET, POST, UPDATE, DELETE operations**.
10. Implement **Get One Student using Query Parameters**.

---

# 🧠 Architecture Used

The project follows **JdbcTemplate Architecture**.

```
Client (Thunder Client / Browser)
        │
        ▼
Controller Layer
        │
        ▼
Service Layer
        │
        ▼
Repository Layer
        │
        ▼
JdbcTemplate
        │
        ▼
DataSource
        │
        ▼
MySQL Database
```

### Flow Explanation

1. Client sends HTTP request.
2. Controller receives request.
3. Controller calls Service layer.
4. Service layer calls Repository layer.
5. Repository executes SQL using **JdbcTemplate**.
6. JdbcTemplate uses **DataSource** to connect to the database.
7. Data is retrieved or modified in MySQL.
8. Response flows back to the Controller and then to the client.

---

# 📂 Project Folder Structure

```
src
 └── main
     └── java
         └── com.example.demo
             │
             ├── controllers
             │      StudentController.java
             │
             ├── services
             │      StudentService.java
             │
             ├── repositories
             │      StudentRepository.java
             │
             ├── entities
             │      Student.java
             │
             ├── config
             │      DatabaseConfig.java
             │      StudentSqlProperties.java
             │
             └── DemoApplication.java
             
resources
 ├── application.properties
 └── static
        form.html
```

---

# 📦 Layer Responsibilities

## 1️⃣ Controller Layer

Handles **HTTP requests and responses**.

Example endpoints:

```
POST /save
GET /students
GET /student?id=5
POST /update
POST /delete
```

Responsibilities:

* Receive request
* Validate request data
* Call service layer
* Return response

---

## 2️⃣ Service Layer

Contains **business logic**.

Responsibilities:

* Acts as a bridge between Controller and Repository
* Implements business rules
* Calls repository methods

---

## 3️⃣ Repository Layer

Handles **database operations**.

Responsibilities:

* Execute SQL queries
* Use JdbcTemplate
* Map results to Java objects

Example operations:

```
saveStudent()
getStudents()
getStudentById()
updateStudent()
deleteStudent()
```

---

## 4️⃣ Entity Layer

Represents the **database table structure**.

Example:

```
Student
   id
   name
   email
```

This is a **POJO class** used to transfer data between layers.

---

## 5️⃣ Config Layer

### DatabaseConfig

Manually configures:

* DataSource
* JdbcTemplate

Spring Boot auto configuration was disabled using:

```
@EnableAutoConfiguration(exclude = {
    DataSourceAutoConfiguration.class,
    DataSourceTransactionManagerAutoConfiguration.class
})
```

This forces manual database configuration.

---

### StudentSqlProperties

Used to load SQL queries from `application.properties` using:

```
@ConfigurationProperties
```

---

# 🗄 SQL Queries (application.properties)

```
student.insert=INSERT INTO student(id,name,email) VALUES (?,?,?)
student.getAll=SELECT * FROM student
student.getById=SELECT * FROM student WHERE id=?
student.update=UPDATE student SET name=?,email=? WHERE id=?
student.delete=DELETE FROM student WHERE id=?
```

Advantages:

* SQL queries are centralized
* Easier to maintain
* No hardcoded SQL in Java classes

---

# ⚙ Configuration Injection Approaches

The mentor required exploring alternatives for injecting properties.

### 1️⃣ @Value Annotation

Example:

```
@Value("${student.insert}")
private String insertStudent;
```

**Advantage**

* Simple
* Easy for small projects

**Disadvantage**

* Not scalable
* Hard to manage many properties

---

### 2️⃣ Environment Interface

```
@Autowired
Environment env;

env.getProperty("student.insert")
```

**Advantage**

* Dynamic property access

---

### 3️⃣ @ConfigurationProperties (Implemented)

```
@ConfigurationProperties(prefix="student")
```

**Advantage**

* Groups related properties
* Cleaner architecture
* Scalable for large applications

---

# 🔌 Key Spring Concepts Used

## Dependency Injection

Spring automatically provides objects using:

```
@Autowired
```

Example:

```
@Autowired
JdbcTemplate jdbcTemplate
```

---

## Bean Creation

Beans created manually:

```
@Bean
DataSource
@Bean
JdbcTemplate
```

Spring manages their lifecycle.

---

# 🧪 API Testing

API endpoints were tested using **Thunder Client (VS Code Extension)**.

Example request:

```
GET /student?id=5
```

Response:

```
{
  "id": 5,
  "name": "vineeth",
  "email": "vineethgcc@gmail.com"
}
```

---

# 🛠 Technologies Used

* Java
* Spring Boot
* JdbcTemplate
* MySQL
* Maven
* Thunder Client
* Git & GitHub

---

# 📈 Key Learnings

Through this project we learned:

* Spring Boot layered architecture
* JdbcTemplate database interaction
* Configuration management
* Query parameter handling
* Dependency Injection
* Bean configuration
* Separation of concerns



# 👨‍💻 Author

**Sheshank Sideshwar Jadala**


