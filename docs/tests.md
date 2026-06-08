# System Test Specification - Asclépio

This document catalogs the system test cases (STC) designed to validate the core functional behaviors, business rules, and security constraints of the Asclépio platform.

---

## 1. Authentication Component (UC01 Validation)

### STC-001: Successful User Authentication (Happy Path)
* **Objective:** Verify that a user with valid credentials can successfully log into the platform.
* **Preconditions:** A user must exist in `tb_user` with active status.
* **Execution Steps:**
  1. Navigate to the Login Screen (UI01).
  2. Input a valid registered CPF into the "Username" field.
  3. Input the matching correct password into the "Password" field.
  4. Click the "Login" button.
* **Expected Result:** The server returns an HTTP 200 OK containing a valid JWT token payload. The frontend application shifts state and redirects the user to their specific profile dashboard layout.

### STC-002: Authentication Failure - Invalid Credentials
* **Objective:** Verify that the system blocks access attempts with mismatched credentials.
* **Execution Steps:**
  1. Navigate to the Login Screen (UI01).
  2. Input a registered CPF into the "Username" field.
  3. Input an incorrect alphanumeric string into the "Password" field.
  4. Click the "Login" button.
* **Expected Result:** The server blocks the request with an HTTP 401 Unauthorized status payload. The UI catches the constraint exception and renders a clear error notification message: *"Invalid username or password"*. No session token is issued.

---

## 2. Patient Management Component (UC03 Validation)

### STC-003: Core Patient Registration Verification
* **Objective:** Validate that the system successfully persists a new patient profile when all required fields across multi-tabs are filled.
* **Preconditions:** User is authenticated as an Administrator or Receptionist. The target CPF must not exist in the database.
* **Execution Steps:**
  1. Navigate to the Manage Person Workspace (UI05) and click "Add New".
  2. In the "Basic Data" Tab (UI06), input valid Name, CPF, Birth Date, Phone, and Email strings.
  3. In the "Address" Tab (UI07), enter a valid Postal Code (CEP) and fill out the location inputs.
  4. In the "Health Insurance" Tab (UI08), input the Provider Name and Card Serial Number criteria.
  5. Click the "Save" action command button.
* **Expected Result:** The system runs mathematical checksum routines on the CPF input. Data is committed into `tb_person` and `tb_patient`. The UI closes the form wizard and presents a success alert container.

### STC-004: Prevent Duplicate Records via CPF Validation
* **Objective:** Ensure the system blocks duplicate profile insertions using an existing database key.
* **Execution Steps:**
  1. Open the patient registration form wizard.
  2. Fill out all input tabs with fresh data, except the CPF field.
  3. Input a CPF number that is already bound to another existing patient profile.
  4. Click "Save".
* **Expected Result:** The persistence layer catches a unique key constraint violation exception. The system halts insertion and displays a validation alert container: *"A profile with this Tax ID (CPF) is already registered in the system"*.

---

## 3. Medical Schedule Component (UC07 Validation)

### STC-005: Create Administrative Time Block (Schedule Block)
* **Objective:** Validate that a Doctor can block off a personal schedule interval, making it unavailable for patient bookings.
* **Preconditions:** User logged in as a Doctor.
* **Execution Steps:**
  1. Access the Calendar Screen (UI12 - Weekly View Preset).
  2. Select an empty future time slot cell array.
  3. Inside the Add Booking Modal (UI14), select the "Block Schedule?" checkbox indicator.
  4. Verify that the Patient Lookup element is automatically disabled by the UI.
  5. Click the "Confirm Booking" action control button.
* **Expected Result:** A new row is persisted into `tb_appointment_booking` with `is_blocked = TRUE` and `id_patient = NULL`. The calendar cell color pattern shifts state to visually represent an unavailable block layout.

---

## 4. Clinical Care Component (UC09, UC10 & UC11 Validation)

### STC-006: Medical Prescription Staging and Permanent Persistence
* **Objective:** Verify that a doctor can dynamically add multiple medication rows onto the interface layout before permanently saving the prescription sheet document.
* **Preconditions:** The Doctor has initiated an active patient care consultation workspace session (UI16).
* **Execution Steps:**
  1. Navigate to the "Prescription" Tab (UI18).
  2. Search and select a catalog medication item, type posology rules, and click "Add to Prescription".
  3. Verify that a new row renders in the grid viewport in a non-persistent state.
  4. Search and append a secondary distinct medication item to the active staging list.
  5. Click the "Save Prescription" button command.
* **Expected Result:** Both line items are committed simultaneously. The database generates a master record header row inside `tb_medical_prescription` and binds two individual transactional child rows within `tb_prescription_item` mapped via foreign keys.