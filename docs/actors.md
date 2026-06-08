# System Actors - Asclépio

This document describes the users and entities (actors) that interact with the Asclépio system, along with their respective roles and access responsibilities.

---

## Actor Profiles

### 1. Administrator (Admin)
* **Description:** The system administrator responsible for the overall configuration and maintenance of the clinic's master data.
* **Responsibilities:**
  * Manage user accounts, credentials, and access permissions.
  * Manage the registration of healthcare professionals (Doctors).
  * Configure system-wide parameters (e.g., direct database insertions for exam types).

### 2. Doctor (Healthcare Professional)
* **Description:** The medical professional who performs consultations, monitors clinical data, and treats patients.
* **Responsibilities:**
  * Define and manage their own medical appointment availability and schedule.
  * Access, insert, and update patient clinical histories (anamnesis, evolution, and notes).
  * Issue medical prescriptions (medications) and request medical tests (exams).
  * Review and analyze exam results forwarded by the system.

### 3. Receptionist (Clerk)
* **Description:** The administrative staff member responsible for front-desk operations and patient customer service.
* **Responsibilities:**
  * Manage patient registration and contact records.
  * Schedule, search, reschedule, and cancel patient appointments based on doctor availability.
  * Receive exam results brought or submitted by patients and register them in the system to forward to the respective doctor.

---

## Summary Matrix

| Actor | Access Level | Primary Core Features |
| :--- | :--- | :--- |
| **Administrator** | Full Access | User Management, System Configuration, Doctor Records |
| **Doctor** | Clinical Access | Medical Agenda, Electronic Health Record (EHR), Prescriptions, Exams |
| **Receptionist** | Administrative Access | Patient Registration, Appointment Booking, Exam Intake |