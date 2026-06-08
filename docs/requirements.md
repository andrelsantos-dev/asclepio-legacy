# System Requirements Specification - Asclépio (Medical Clinic Management)

## 1. Functional Requirements (FR)

| ID | Requirement Description |
| :--- | :--- |
| **FR-001** | The system must manage the registration of healthcare professionals working at the clinic (insert, delete, update, and query). |
| **FR-002** | The system must manage users who will have access to the platform, defining specific access permissions for each feature. |
| **FR-003** | The system must control the available days and time slots for scheduling appointments for each doctor practicing at the clinic. |
| **FR-004** | The system must manage the registration of patients treated at the clinic (insert, delete, update, and query). |
| **FR-005** | The system must manage the patient's clinical history, storing prescribed medications, requested medical tests (exams), and their respective results (insert, delete, update, and query). |
| **FR-006** | The system must manage the scheduling of patient appointments according to the doctors' availability. |
| **FR-007** | The system must provide options to book, search, and cancel appointments, as well as record appointment history to identify medical care statistics. |
| **FR-008** | The system must provide a record of prescription issuance for patient medications. |
| **FR-009** | The system must manage medical exam requests for patients. |
| **FR-010** | The system must manage the receipt of exam results completed by the patient, forwarding the outcome to the doctor and, if requested, delivering the results to the patient. |
| **FR-011** | The system must support the available types of medical exams. Exam types will not be registered through the system application interface, but rather inserted directly into the database. |
| **FR-012** | The system must manage the names of medications that can be included in medical prescriptions. |
| **FR-013** | The medication records must include the generic name, brand name, and manufacturer. |

## 2. Non-Functional Requirements (NFR)

| ID | Category | Requirement Description |
| :--- | :--- | :--- |
| **NFR-001** | **Data Persistence / Business Rule** | Data deletion does not necessarily mean physical deletion (removing the record from the database). It can be a logical deletion instead (e.g., through a status change / soft delete). |
| **NFR-002** | **Usability / Portability** | The system must be responsive, meaning it can be operated seamlessly across computers, tablets, and smartphones. |
| **NFR-003** | **Architecture / Tech Stack** | It is recommended to use *Bootstrap* as the Front-end CSS framework. |
| **NFR-004** | **Architecture / Frontend** | The frontend application must be developed using *Angular*, decoupled from the backend layer. |
| **NFR-005** | **Security / Authentication** | Access control and session management must be implemented using secure *JWT (JSON Web Tokens)* authentication. |
| **NFR-006** | **Database Architecture** | The persistent storage layer must use a relational database management system (RDBMS) configured with foreign key constraints to ensure data integrity. |
