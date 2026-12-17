# Asclepio Legacy

## Overview

Asclepio Legacy is a medical clinic management system originally developed in 2019 as a postgraduate capstone project.

The platform was designed to support small and medium-sized medical clinics by providing features for patient registration, appointment scheduling, consultations, prescription management, and exam requests.

This repository preserves the original implementation, documentation, and academic material associated with the project as a historical reference.

---

## Main Features

* User authentication and authorization
* Patient management
* Doctor management
* Receptionist management
* Administrator management
* Appointment scheduling
* Medical consultations
* Prescription generation and tracking
* Prescription history
* Exam request management
* Patient medical history

---

## Technology Stack

### Backend

* Java 8
* Spring Boot 2.1.2
* Spring Data JPA
* Spring Security
* JWT Authentication
* ModelMapper
* Gradle

### Frontend

* Angular 7
* Bootstrap 4
* CoreUI
* ngx-bootstrap
* ngx-mask
* ngx-toastr
* ngx-print
* angular-calendar

### Database

* MySQL

---

## Architecture

The solution follows a traditional client-server architecture composed of three major layers:

```mermaid
graph TD
    A[Angular 7 SPA] --> B[Spring Boot REST API]
    B --> C[MySQL]

    %% Estilização minimalista para combinar com o README limpo
    style A fill:#f9f9f9,stroke:#333,stroke-width:2px
    style B fill:#f9f9f9,stroke:#333,stroke-width:2px
    style C fill:#f9f9f9,stroke:#333,stroke-width:2px
```

Additional architectural details are available in:

```text
docs/architecture.md
```

---

## Documentation

The complete project documentation is available in the `docs` directory.

| Document          | Description                                 |
| ----------------- | ------------------------------------------- |
| `actors.md`       | System actors and responsibilities          |
| `requirements.md` | Functional and non-functional requirements  |
| `architecture.md` | Architectural design and technology stack   |
| `database.md`     | Database structure and entity relationships |
| `interfaces.md`   | User interface specification                |
| `tests.md`        | Test scenarios and validation procedures    |
| `use-cases/`      | Detailed use case specifications            |

---

## Functional Scope

The system supports the following business processes:

* User authentication
* Doctor registration and management
* Patient registration and management
* Appointment scheduling
* Medical consultations
* Prescription generation
* Prescription history tracking
* Exam requests
* Patient medical record consultation

---

## Screenshots

Representative application screenshots are available under:

```text
docs/assets/ui-screenshots/
```

The repository contains examples of:

* Authentication screens
* Patient management workflows
* Doctor management workflows
* Appointment scheduling
* Medical consultations
* Prescription management
* Exam requests

---

## Database

Database documentation and the entity-relationship diagram are available in:

```text
docs/database.md
```

The original database schema was designed in Portuguese and has been preserved as part of the historical implementation.

---

## Testing

Test scenarios and validation procedures are documented in:

```text
docs/tests.md
```

The test documentation includes functional validation scenarios covering authentication, appointment scheduling, patient management, prescription issuance, and exam requests.

---

## Academic Material

This project originated as a postgraduate capstone project completed in 2019.

The original academic dissertation (written in Portuguese) is available at:

```text
academic/asclepio-dissertation-2019.pdf
```

The dissertation documents:

* Project objectives
* Requirements analysis
* System architecture
* Technology selection
* Database design
* Implementation details
* Validation and testing activities

---

## Running Locally

### Prerequisites

* Docker
* Docker Compose

### Start the Environment

```bash
docker compose up --build
```

### Available Services

| Service               | URL                                   |
| --------------------- | ------------------------------------- |
| Frontend              | http://localhost:4200                 |
| Backend API           | http://localhost:8080                 |
| OpenAPI Documentation | http://localhost:8080/swagger-ui.html |

---

## Demo Credentials

The repository includes a default administrator account for demonstration purposes.

| Profile       | Username | Password    |
| ------------- | -------- | ----------- |
| Administrator | admin    | Clinica2019 |

These credentials are intended exclusively for local evaluation of the historical project.

---

## API Documentation

The backend exposes an OpenAPI/Swagger interface for API exploration and testing.

After starting the environment, the documentation is available at:

```text
http://localhost:8080/swagger-ui.html
```

---

## Known Limitations

As this repository preserves the original 2019 implementation, some functional and usability limitations have been intentionally preserved.

Examples include:

* Inconsistent client-side validation in some workflows.
* Legacy date picker constraints on specific forms.
* Limited error feedback in certain frontend interactions.

These behaviors are documented as part of the historical implementation and have not been modified to preserve the original project characteristics.

---

## Historical Context

Asclepio Legacy represents the original implementation developed in 2019.

This repository is maintained as a historical reference and portfolio artifact documenting the project's original architecture, requirements, implementation decisions, and academic research.

A modern architectural evolution of the solution is being developed separately under the **Asclepio Platform** initiative, where contemporary software engineering practices such as automated database migrations, integration testing, multitenancy, cloud-native deployment, observability, and modern architecture patterns are being explored.

---

## Project Status

**Status: Archived — No longer maintained.**

Asclepio Legacy is preserved as a historical reference and portfolio project documenting the original implementation developed in 2019.

No further development, dependency updates, bug fixes, or security patches are planned for this repository.

The project uses legacy technologies, including Angular 7, and contains dependencies with known security vulnerabilities identified during a dependency audit in December 2026.

**Security Notice:**
- Dependencies have not been updated to address the identified vulnerabilities.
- The application is not recommended for production use.
- Running the application is intended only for historical study and local evaluation in an isolated environment.
- Users should review dependencies and security implications before attempting to execute the project.

The architectural evolution of this solution is being developed separately under the Asclepio Platform initiative.

---

## License

This project is provided for educational, historical, and portfolio purposes.
