# Database Specification - Asclépio

This document outlines the physical database schema, table structures, constraints, and data dictionaries used across the Asclépio platform.

---

## 1. Entity-Relationship Diagram (ERD)
The persistence layer is implemented using a relational database schema. The diagram below illustrates the tables, primary keys (PK), foreign keys (FK), and structural cardinally rules.

![Asclépio Entity-Relationship Diagram](assets/database/entity-relationship-diagram.png)

---

## 2. Data Dictionary

### 2.1. Table: `tb_user`
Stores authentication credentials, security payload states, and access profiles mapped against JSON Web Tokens (JWT).

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_user** | BIGINT | Yes | - | No | Auto-increment | Primary key for user authentication records. |
| **username** | VARCHAR(14) | - | - | No | - | Unique login identifier (User's Tax ID / CPF format). |
| **password** | VARCHAR(255) | - | - | No | - | Encrypted hash string of the user password. |
| **profile_role**| VARCHAR(20) | - | - | No | - | Access authorization scope. Enum: `ADMIN`, `DOCTOR`, `RECEPTIONIST`. |
| **is_active** | BOOLEAN | - | - | No | `TRUE` | Soft-delete status indicator toggle flags. |

---

### 2.2. Table: `tb_person`
The baseline foundational superclass data table containing shared demographic metadata for all physical individuals in the platform.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_person** | BIGINT | Yes | - | No | Auto-increment | Central physical identity record serial token key. |
| **id_user** | BIGINT | - | Yes | Yes | `NULL` | Points to `tb_user(id_user)`. Links credentials to the identity. |
| **full_name** | VARCHAR(100) | - | - | No | - | Full legal registry profile name string. |
| **cpf** | VARCHAR(11) | - | - | No | - | Unique Brazilian identity tax number string. Unique Index. |
| **date_of_birth**| DATE | - | - | No | - | Real date marking calendar day of birth. |
| **phone** | VARCHAR(15) | - | - | No | - | Contact layout string including local area dialing codes. |
| **email** | VARCHAR(80) | - | - | No | - | Electronic notification address destination. Unique Index. |
| **postal_code** | VARCHAR(8) | - | - | No | - | Location catalog identifier (CEP format code). |
| **street** | VARCHAR(100) | - | - | No | - | Public standard road address descriptor text. |
| **number** | VARCHAR(10) | - | - | No | - | Building or house location identifying identifier. |
| **neighborhood**| VARCHAR(50) | - | - | No | - | District borough metadata name. |
| **city** | VARCHAR(50) | - | - | No | - | Municipality territorial administrative boundary entry. |
| **state_uf** | CHAR(2) | - | - | No | - | Geographic state boundary two-letter key (e.g., 'PE'). |

---

### 2.3. Table: `tb_administrator`
Subclass extension mapped to track structural identities handling high-level enterprise application configuration management.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_administrator** | BIGINT | Yes | Yes | No | - | Points to `tb_person(id_person)`. Implements class inheritance pattern. |

---

### 2.4. Table: `tb_receptionist`
Subclass extension mapping front-office operational staff running daily booking registries.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_receptionist** | BIGINT | Yes | Yes | No | - | Points to `tb_person(id_person)`. Implements class inheritance pattern. |

---

### 2.5. Table: `tb_doctor`
Subclass extension mapping the clinical medical staff. Stores licensing credentials required for issuing formal prescriptions and exam orders.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_doctor** | BIGINT | Yes | Yes | No | - | Points to `tb_person(id_person)`. Implements class inheritance pattern. |
| **crm** | VARCHAR(15) | - | - | No | - | Regional Medical Council registration number code. Unique Index. |
| **specialization**| VARCHAR(50) | - | - | No | - | Active medical field/specialty classification string. |

---

### 2.6. Table: `tb_patient`
Subclass extension mapping patients registered for consultations. Links individuals to their respective healthcare coverage.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_patient** | BIGINT | Yes | Yes | No | - | Points to `tb_person(id_person)`. Implements class inheritance pattern. |
| **insurance_provider**| VARCHAR(50) | - | - | No | - | Name of the health insurance company (e.g., Unimed). |
| **insurance_card_number**| VARCHAR(30) | - | - | No | - | Unique policy number identifier within the insurance provider. |
| **insurance_expiration_date**| DATE | - | - | No | - | Verification deadline date for insurance coverage validity. |

---

### 2.7. Table: `tb_medication`
Stores the clinic's global pharmacy and medication catalog used to populate medical prescription forms.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_medication** | BIGINT | Yes | - | No | Auto-increment | Primary key for core medication records. |
| **generic_name** | VARCHAR(100) | - | - | No | - | Active chemical ingredient name string. |
| **brand_name** | VARCHAR(100) | - | - | No | - | Commercial/factory brand name of the medication. |
| **manufacturer** | VARCHAR(80) | - | - | No | - | Laboratory or pharmaceutical company name string. |
| **is_active** | BOOLEAN | - | - | No | `TRUE` | Soft-delete indicator. Controls if the medication is hidden from selection. |

---

### 2.8. Table: `tb_appointment_booking`
Manages the calendar schedule time intervals, patient bookings, and organizational time blocks.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_booking** | BIGINT | Yes | - | No | Auto-increment | Primary key for scheduling events. |
| **id_doctor** | BIGINT | - | Yes | No | - | Points to `tb_doctor(id_doctor)`. Professional bound to slot. |
| **id_patient** | BIGINT | - | Yes | Yes | `NULL` | Points to `tb_patient(id_patient)`. Nullable if it is a block. |
| **start_timestamp**| TIMESTAMP | - | - | No | - | Exact calendar date and opening time boundary. |
| **end_timestamp** | TIMESTAMP | - | - | No | - | Exact calendar date and closing time boundary. |
| **is_blocked** | BOOLEAN | - | - | No | `FALSE` | Toggle flag indicating if the slot is an administrative block. |

---

### 2.9. Table: `tb_consultation_record`
Stores the core clinical documentation processed during an active medical appointment workflow session.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_consultation**| BIGINT | Yes | - | No | Auto-increment | Primary key for clinical care records. |
| **id_booking** | BIGINT | - | Yes | No | - | Points to `tb_appointment_booking(id_booking)`. Links session to schedule. |
| **anamnesis_notes**| TEXT | - | - | Yes | `NULL` | Patient baseline health background text notes. |
| **symptoms_notes** | TEXT | - | - | Yes | `NULL` | Active symptoms and patient complaints text entry. |
| **assessment_notes**| TEXT | - | - | Yes | `NULL` | Notes from medical physical examination evaluations. |
| **diagnostic_hypothesis**| TEXT| - | - | Yes | `NULL` | Medical operational assessment or tentative diagnostic conclusion. |
| **created_at** | TIMESTAMP | - | - | No | `CURRENT_TIMESTAMP`| Chronological record initialization audit mark. |

---

### 2.10. Table: `tb_medical_prescription`
Wrappers operational headers tracking individual prescription document collections distributed to a patient.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_prescription**| BIGINT | Yes | - | No | Auto-increment | Primary key for prescription documents. |
| **id_consultation**| BIGINT | - | Yes | No | - | Points to `tb_consultation_record(id_consultation)`. Session origin reference. |
| **issued_date** | TIMESTAMP | - | - | No | `CURRENT_TIMESTAMP`| Calendar execution log timestamp tracking distribution. |

---

### 2.11. Table: `tb_prescription_item`
Transactional line items map holding many prescription rows attached to a single master header.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_item** | BIGINT | Yes | - | No | Auto-increment | Primary unique token tracking the internal structural position. |
| **id_prescription**| BIGINT | - | Yes | No | - | Points to `tb_medical_prescription(id_prescription)`. Parent context. |
| **id_medication** | BIGINT | - | Yes | No | - | Points to `tb_medication(id_medication)`. Linked catalog entity. |
| **dosage_instructions**| TEXT| - | - | No | - | Specific posology operational rules configuration. |

---

### 2.12. Table: `tb_exam_request`
Header framework grouping multiple diagnostic laboratory operations demanded by doctors.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_exam_request**| BIGINT | Yes | - | No | Auto-increment | Central tracking key for the examination order group. |
| **id_consultation**| BIGINT | - | Yes | No | - | Points to `tb_consultation_record(id_consultation)`. Parent clinical interaction. |
| **requested_date** | TIMESTAMP | - | - | No | `CURRENT_TIMESTAMP`| Chronological date tracing request creation. |

---

### 2.13. Table: `tb_exam_item`
Individual diagnostic procedures inside an order group. Holds TUSS records and houses written evaluation findings.

| Column Name | Data Type | PK | FK | Nullable | Default | Description / Constraints |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **id_exam_item** | BIGINT | Yes | - | No | Auto-increment | Primary record identifier index marker row token. |
| **id_exam_request**| BIGINT | - | Yes | No | - | Points to `tb_exam_request(id_exam_request)`. Parent framework header link. |
| **exam_name_tuss** | VARCHAR(150) | - | - | No | - | Examination name standard reference string based on TUSS registry index maps. |
| **report_findings**| TEXT | - | - | Yes | `NULL` | Official diagnostic text conclusion statement summary written by the doctor (*laudo*). |
| **status_progress**| VARCHAR(20) | - | - | No | `'PENDING'` | Tracking operational index workflow state machine. Enum: `PENDING`, `COMPLETED`. |