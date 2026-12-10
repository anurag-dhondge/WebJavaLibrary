# 📚 LIBRARY MANAGEMENT SYSTEM

### A Modern REST API for Intelligent Library Inventory & Publisher Management

\<p align="center">
&#x20; \<strong>JAVA 21 · SPRING BOOT · SPRING DATA JPA · MYSQL\</strong>
\</p>

\<p align="center">
&#x20; A clean, structured and scalable backend application designed to simplify book inventory operations, publisher management, stock monitoring and dynamic price updates through RESTful APIs.
\</p>

\<p align="center">
&#x20; \<img src="[https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)" />
&#x20; \<img src="[https://img.shields.io/badge/Spring_Boot-3.5.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white](https://img.shields.io/badge/Spring_Boot-3.5.x-6DB33F?style=for-the-badge\&logo=springboot\&logoColor=white)" />
&#x20; \<img src="[https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)" />
&#x20; \<img src="[https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge\&logo=apachemaven\&logoColor=white)" />
&#x20; \<img src="[https://img.shields.io/badge/REST-API-8A2BE2?style=for-the-badge](https://img.shields.io/badge/REST-API-8A2BE2?style=for-the-badge)" />
\</p>

---

## ◈ 01. PROJECT OVERVIEW

**Library Management REST API** is a backend application built using Spring Boot and MySQL to handle essential library operations through well-defined REST endpoints.

The application follows a layered architecture that separates controllers, services, repositories, entities and DTOs, making the codebase easier to maintain, test and extend.

### Core Capabilities

| Capability             | Description                                            |
| :--------------------- | :----------------------------------------------------- |
| Publisher Discovery    | Retrieve publishers based on their country.            |
| Book Registration      | Add books and associate them with existing publishers. |
| Availability Filtering | Retrieve books by category where stock is available.   |
| Inventory Cleanup      | Remove out-of-stock books for a specific publisher.    |
| Dynamic Pricing        | Update book prices using PUT and PATCH endpoints.      |
| Centralized Exceptions | Handle validation and application errors consistently. |

---

## ◈ 02. TECHNOLOGY STACK

| Layer                   | Technology              |
| :---------------------- | :---------------------- |
| Programming Language    | Java 21                 |
| Backend Framework       | Spring Boot 3.5.x       |
| ORM                     | Hibernate               |
| Data Access             | Spring Data JPA         |
| Database                | MySQL 8                 |
| Build Automation        | Maven                   |
| API Testing             | Postman                 |
| Development Environment | Spring Tool Suite (STS) |

---

## ◈ 03. SYSTEM ARCHITECTURE

The application follows a layered architecture to maintain separation of concerns and ensure a clean flow of data.

```text
                  CLIENT
              (POSTMAN / HTTP)
                     |
                     v
             PRESENTATION LAYER
              LibraryController
                     |
                     v
               SERVICE LAYER
        LibraryService / Implementation
                     |
                     v
             REPOSITORY LAYER
       BookRepository / PublisherRepository
                     |
                     v
             PERSISTENCE LAYER
             Spring Data JPA
                 Hibernate
                     |
                     v
              DATABASE LAYER
                MySQL 8
               library_db
```

### Architectural Principles

- **Separation of Concerns:** Each layer has a clearly defined responsibility.
- **Dependency Injection:** Spring manages application components.
- **DTO Pattern:** Request and response objects are separated from database entities.
- **Repository Abstraction:** Database operations are handled through Spring Data JPA.
- **Centralized Error Handling:** Exceptions are managed through `@RestControllerAdvice`.

---

## ◈ 04. PROJECT STRUCTURE

```text
library-management/
│
├── src/
│   ├── main/
│   │   ├── java/com/library/
│   │   │   │
│   │   │   ├── LibraryManagementApplication.java
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── LibraryController.java
│   │   │   │
│   │   │   ├── dto/
│   │   │   │   ├── BookRequestDTO.java
│   │   │   │   ├── BookResponseDTO.java
│   │   │   │   └── PriceUpdateDTO.java
│   │   │   │
│   │   │   ├── entity/
│   │   │   │   ├── Book.java
│   │   │   │   └── Publisher.java
│   │   │   │
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── BookRepository.java
│   │   │   │   └── PublisherRepository.java
│   │   │   │
│   │   │   └── service/
│   │   │       ├── LibraryService.java
│   │   │       └── LibraryServiceImpl.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/library/
│           └── LibraryManagementApplicationTests.java
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## ◈ 05. DATABASE DESIGN

**Database:** `library_db`

### Publisher Table

| Column  | Data Type | Description       |
| :------ | :-------- | :---------------- |
| id      | BIGINT    | Primary key       |
| name    | VARCHAR   | Publisher name    |
| country | VARCHAR   | Publisher country |
| email   | VARCHAR   | Publisher email   |

### Book Table

| Column         | Data Type     | Description     |
| :------------- | :------------ | :-------------- |
| id             | BIGINT        | Primary key     |
| title          | VARCHAR       | Book title      |
| author         | VARCHAR       | Book author     |
| category       | VARCHAR       | Book category   |
| price          | DECIMAL(10,2) | Book price      |
| stock_quantity | INTEGER       | Available stock |
| publisher_id   | BIGINT        | Foreign key     |

### Entity Relationship

```text
       PUBLISHER
    ┌───────────────┐
    │ id (PK)       │
    │ name          │
    │ country       │
    │ email         │
    └───────────────┘
            |
            | 1
            |
            | *
    ┌───────────────┐
    │ BOOK          │
    │ id (PK)       │
    │ title         │
    │ author        │
    │ category      │
    │ price         │
    │ stockQuantity │
    │ publisher_id  │
    └───────────────┘
```

**Relationship:** Unidirectional `@ManyToOne` from `Book` to `Publisher`.

A book references its publisher, while the publisher entity does not maintain a collection of books.

---

## ◈ 06. REST API DOCUMENTATION

**Base URL**

```text
http://localhost:8080
```

### API Summary

| HTTP Method | Endpoint                                           | Operation                  |
| :---------: | :------------------------------------------------- | :------------------------- |
|     GET     | `/publishers?country=India`                        | Find publishers by country |
|     POST    | `/books`                                           | Register a new book        |
|     GET     | `/books/available?category=Software%20Engineering` | Find available books       |
|    DELETE   | `/publishers/{publisherId}/books/out-of-stock`     | Delete zero-stock books    |
|     PUT     | `/publishers/{publisherId}/books/price`            | Update book price          |
|    PATCH    | `/publishers/{publisherId}/books/price`            | Update book price          |

### 6.1 Publisher Discovery

**GET** `/publishers?country=India`

Retrieves publishers matching the supplied country.

### 6.2 Register a New Book

**POST** `/books`

Request Body:

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Software Engineering",
  "price": 550.00,
  "stockQuantity": 10,
  "publisherId": 1
}
```

Example Response:

```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Software Engineering",
  "price": 550.00,
  "stockQuantity": 10,
  "publisherName": "Jaico Publishing House"
}
```

**Success Status:** `201 Created`

### 6.3 Retrieve Available Books

**GET** `/books/available?category=Software%20Engineering`

Returns books belonging to the requested category with:

```sql
WHERE category = ?
AND stock_quantity > 0;
```

**Success Status:** `200 OK`

### 6.4 Remove Out-of-Stock Books

**DELETE** `/publishers/1/books/out-of-stock`

Deletes all books associated with the specified publisher where stock quantity is zero.

Example Response:

```json
{
  "message": "Deleted 2 out-of-stock book(s) for publisher ID 1.",
  "deletedCount": 2
}
```

The deletion operation is executed transactionally.

**Success Status:** `200 OK`

### 6.5 Update Book Price

**PUT / PATCH**

`/publishers/1/books/price`

Request Body:

```json
{
  "title": "Clean Code",
  "price": 499.00
}
```

Updates the price of the specified book belonging to the publisher.

**Success Status:** `200 OK`

---

## ◈ 07. VALIDATION & EXCEPTION HANDLING

The application uses Jakarta Bean Validation and centralized exception handling.

### Validation Rules

| Field         | Validation                    |
| :------------ | :---------------------------- |
| title         | Must not be blank             |
| author        | Must not be blank             |
| category      | Must not be blank             |
| price         | Must be greater than zero     |
| stockQuantity | Must be zero or greater       |
| publisherId   | Must be a positive identifier |

### HTTP Status Handling

| Status Code | Meaning                               |
| :---------: | :------------------------------------ |
|     200     | Request completed successfully        |
|     201     | Resource created successfully         |
|     400     | Invalid request or validation failure |
|     404     | Requested resource not found          |
|     500     | Unexpected server error               |

Example Error Response:

```json
{
  "timestamp": "2026-12-10T17:12:00",
  "status": 404,
  "error": "Not Found",
  "message": "Publisher not found with ID: 99",
  "path": "/books"
}
```

---

## ◈ 08. INSTALLATION & EXECUTION

### Prerequisites

- Java Development Kit 21
- MySQL Server 8
- Maven 3.9+
- STS / IntelliJ IDEA
- Postman

### Step 1 — Clone Repository

```bash
git clone https://github.com/anurag-dhondge/library-management.git
```

```bash
cd library-management
```

### Step 2 — Create Database

```sql
CREATE DATABASE library_db;
```

### Step 3 — Configure MySQL

Open:

`src/main/resources/application.properties`

Configure your credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC

spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Alternatively, configure the `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` environment variables.

### Step 4 — Build Application

```bash
mvn clean package
```

### Step 5 — Run Application

```bash
mvn spring-boot:run
```

### Application Running

```text
Server:   http://localhost:8080
Database: library_db
Status:   Running
```

---

## ◈ 09. SAMPLE DATABASE DATA

Execute the following SQL statements to insert sample publishers:

```sql
INSERT INTO publishers (name, country, email)
VALUES
('Jaico Publishing House', 'India', 'contact@jaicobooks.com'),
('O''Reilly Media', 'USA', 'info@oreilly.com');
```

The application uses Hibernate schema generation with `ddl-auto=update` for development.

---

## ◈ 10. ENGINEERING HIGHLIGHTS

| Concept                | Implementation                    |
| :--------------------- | :-------------------------------- |
| Layered Architecture   | Controller → Service → Repository |
| ORM                    | Hibernate                         |
| Entity Relationship    | Unidirectional Many-to-One        |
| DTO Pattern            | Request and Response DTOs         |
| Validation             | Jakarta Bean Validation           |
| Exception Handling     | `@RestControllerAdvice`           |
| Transaction Management | `@Transactional`                  |
| Price Precision        | `BigDecimal`                      |
| Data Access            | Spring Data JPA                   |
| Database               | MySQL                             |

---

## ◈ 11. FUTURE ENHANCEMENTS

- JWT-based authentication and authorization.
- Role-based access control for librarians and administrators.
- Pagination and sorting for book listings.
- Book borrowing and return workflows.
- Fine calculation and overdue tracking.
- API documentation using Swagger / OpenAPI.
- Database versioning with Flyway or Liquibase.

---

## ◈ 12. AUTHOR

\<p align="center">   \<strong>ANURAG DHONDGE\</strong>\<br/>   Java Backend Developer | AI & Machine Learning Engineer   \<br/>\<br/>   \<a href="[https://github.com/anurag-dhondge](https://github.com/anurag-dhondge)">GitHub\</a>   \&nbsp; • \&nbsp;   \<a href="[https://linkedin.com/in/anuragd2004](https://linkedin.com/in/anuragd2004)">LinkedIn\</a> \</p>

---

\<p align="center">
&#x20; \<strong>BUILT WITH JAVA & SPRING BOOT\</strong>
&#x20; \<br/>
&#x20; \<sub>Clean Architecture. Reliable APIs. Structured Engineering.\</sub>
\</p>
