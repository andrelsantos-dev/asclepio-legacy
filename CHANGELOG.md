# Changelog

## v1.3.1

### Fixed

* Fixed character encoding issues during MySQL database initialization.
* Fixed startup synchronization issues between backend and database containers.

### Root Cause

1. MySQL initialization scripts containing UTF-8 encoded data were executed using incompatible client character settings, resulting in corrupted accented characters and incomplete data imports.
2. The backend container could start before the database was fully ready to accept connections.

### Resolution

1. Standardized MySQL initialization using UTF-8 (`utf8mb4`) and disabled client charset negotiation through `--character-set-client-handshake=FALSE`.
2. Added Docker health checks and startup dependency validation to ensure the backend starts only after the database becomes available.

---

## v1.3.0

### Added

* Frontend containerization.
* Angular application integration with Docker Compose.
* Updated deployment documentation.

---

## v1.2.0

### Added

* Restored original backend source code.
* Added OpenAPI documentation.
* Added backend Docker containerization.

---

## v1.1.0

### Added

* MySQL containerization.
* Automated database initialization scripts.

---

## v1.0.0

### Added

* Preserved academic documentation.
* Reorganized repository structure.
* Published dissertation and project artifacts.
