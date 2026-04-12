# Library Management System

A RESTful backend application for managing library operations — including book inventory, user accounts, and loan tracking — built with Spring Boot and secured with JWT authentication.

## 🛠 Tech Stack

- **Java 17**
- **Spring Boot 3.4.2**
- **Spring Security + JWT**
- **Spring Data JPA + Hibernate**
- **PostgreSQL**
- **Docker & Docker Compose**
- **Lombok**
- **ModelMapper**
- **Springdoc OpenAPI (Swagger UI)**


## Getting Started

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) installed and running
- Java 17+
- Gradle

### Run with Docker

```bash
docker-compose up --build
```

The application will be available at `http://localhost:8080`

### Run Locally (IntelliJ)

1. Start only the database via Docker:
```bash
docker-compose up postgres-db -d
```

2. Run the application from IntelliJ IDEA using the `LibraryManagementSystemApplication` main class.

---

## API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/v1/auth/register` | Register a new user |
| POST | `/v1/auth/login` | Login and receive JWT token |

### Books
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/v1/books` | Add a new book |
| GET | `/v1/books/{id}` | Get book by ID |
| GET | `/v1/books/all` | Get all books (paginated) |
| PUT | `/v1/books/update/{id}` | Update a book |
| DELETE | `/v1/books/{id}` | Soft delete a book |

### Loans
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/v1/loans` | Create a loan |
| GET | `/v1/loans/{id}` | Get loan by ID |
| PUT | `/v1/loans/return/{id}` | Return a book |


## API Documentation

Swagger UI is available at:
```
http://localhost:8080/swagger-ui/index.html
```

## Configuration

`src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/library
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

## Docker Setup

The `docker-compose.yml` includes two services:

- **postgres-db** — PostgreSQL 15 database
- **spring-app** — Spring Boot application

## Project Structure

```
src/main/java/org/example/librarymanagementsystem/
├── config/          # Security and app configuration
├── controller/      # REST controllers (Auth, Book, Loan)
├── dto/             # Data transfer objects
├── entity/          # JPA entities
├── enums/           # Enumerations
├── exception/       # Custom exception handlers
├── repository/      # Spring Data JPA repositories
└── service/         # Business logic
    └── impl/        # Service implementations
```

## Security

All endpoints except `/v1/auth/**` require a valid JWT token in the `Authorization` header:

```
Authorization: Bearer <your_token>
```
