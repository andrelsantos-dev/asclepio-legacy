# Architectural Design Document - Asclepio

## 1. Architectural Overview

Asclepio was designed as a web-based medical clinic management system following a traditional client-server architecture.

The solution is composed of three main layers:

* Presentation Layer (Frontend)
* Application Layer (Backend)
* Data Persistence Layer (Database)

The frontend and backend are deployed as independent applications and communicate through RESTful HTTP APIs.

---

## 2. High-Level Architecture

```mermaid
graph TD
    %% System Components
    A["📦 Angular Frontend Client"]
    B["⚙️ Spring Boot API Business & Security"]
    C["🗄️ MySQL Relational Database"]

    %% Flow
    A -->|HTTP / JSON| B
    B -->|JPA / Hibernate| C

    %% Style for GitHub
    style A fill:#e3f2fd,stroke:#1e88e5,stroke-width:2px,color:#0d47a1
    style B fill:#e8f5e9,stroke:#43a047,stroke-width:2px,color:#1b5e20
    style C fill:#fff3e0,stroke:#fb8c00,stroke-width:2px,color:#e65100
```

---

## 3. Technology Stack

### Backend

The backend application was developed using Java and the Spring ecosystem.

| Component      | Technology           |
| -------------- | -------------------- |
| Language       | Java 8               |
| Framework      | Spring Boot 2.1.2    |
| Security       | Spring Security      |
| Authentication | JWT (JSON Web Token) |
| Persistence    | Spring Data JPA      |
| Object Mapping | ModelMapper          |
| Build Tool     | Gradle               |

### Frontend

The frontend application was developed as a Single Page Application (SPA).

| Component          | Technology       |
| ------------------ | ---------------- |
| Framework          | Angular 7        |
| UI Framework       | Bootstrap 4      |
| Template           | CoreUI           |
| Calendar Component | angular-calendar |
| Form Masking       | ngx-mask         |
| Notifications      | ngx-toastr       |
| Printing Support   | ngx-print        |
| UI Components      | ngx-bootstrap    |

### Database

| Component          | Technology          |
| ------------------ | ------------------- |
| Database Engine    | MySQL               |
| Access Strategy    | Spring Data JPA     |
| Relationship Model | Relational Database |

---

## 4. Authentication and Authorization

Authentication is implemented using JSON Web Tokens (JWT).

### Authentication Flow

1. The user submits credentials through the login screen.
2. The backend validates the credentials using Spring Security.
3. A JWT token is generated and returned to the client.
4. The frontend stores the token.
5. Subsequent requests include the token in the Authorization header.
6. Protected endpoints validate the token before processing requests.

Example:

```http
Authorization: Bearer <jwt-token>
```

---

## 5. Backend Layer Organization

The backend follows a layered architecture to separate responsibilities.

```text
com.asclepio
├── config
├── controllers
├── dto
├── models
├── repositories
├── services
└── exceptions
```

### Responsibilities

#### Controllers

Expose REST endpoints and handle HTTP requests and responses.

#### Services

Implement business rules and application workflows.

#### Repositories

Provide access to persistent data using Spring Data JPA.

#### Models

Represent domain entities and database mappings.

#### Configuration

Contains security and application configuration components.

---

## 6. Frontend Architecture

The frontend follows Angular's modular architecture.

Main responsibilities include:

* User authentication
* Navigation and routing
* Appointment scheduling
* Patient management
* Doctor management
* Prescription management
* Exam request management

The user interface was built using Bootstrap 4 and CoreUI to provide responsive layouts for desktop, tablet, and mobile devices.

---

## 7. Data Persistence

The persistence layer is implemented using MySQL and Spring Data JPA.

Key characteristics:

* Relational database model
* Foreign key constraints
* Entity-based persistence
* Repository abstraction through Spring Data JPA
* Transaction management handled by Spring Framework

The complete database structure is documented in:

```text
docs/database.md
```

---

## 8. Architectural Decisions

The following decisions guided the implementation of the project:

| Decision              | Motivation                                                   |
| --------------------- | ------------------------------------------------------------ |
| Spring Boot           | Simplify application configuration and dependency management |
| Spring Data JPA       | Reduce boilerplate code for data access                      |
| Spring Security + JWT | Implement stateless authentication and authorization         |
| Angular 7             | Build a modern Single Page Application                       |
| Bootstrap 4           | Provide responsive user interfaces                           |
| MySQL                 | Familiarity with SQL databases and broad hosting support     |
| CoreUI                | Accelerate dashboard and navigation development              |

---

## 9. Historical Context

This document describes the original architecture adopted during the development of Asclepio in 2019.

The technologies, versions, and design decisions documented here reflect the original implementation and are preserved as part of the project's historical record.