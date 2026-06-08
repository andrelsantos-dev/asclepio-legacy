# UC03 – Manage Patients

This document describes the use case for managing patient records within the Asclépio platform.

---

## 1. Brief Description
This use case allows the Administrator or the Receptionist to manage the lifecycle of patient records, including registering new patients, searching, editing, and deactivating profiles.

## 2. Actors
* **Administrator** 
* **Receptionist** 

## 3. Preconditions
* The user must be authenticated with either the **Administrator** or **Receptionist** profile.

## 4. Associated Interfaces
* **UI005** - Manage Person Screen 
* **UI006** - Basic Data Registration Tab 
* **UI007** - Address Registration Tab 
* **UI008** - Patient Health Insurance Registration Tab 

---

## 5. Flow of Events

### 5.1. Main Flow: View Registered Patients
1. The user requests to manage patient records.
2. The system retrieves and displays a list of all patients currently registered in the platform.
3. The user selects an action (Register New, Edit, or Delete).
4. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Register New Patient
* **Preconditions:** The patient's Tax ID (CPF) must not exist in the database.
1. The user selects the "New Patient" action.
2. The system displays the registration form containing basic data, address, and health insurance fields.
3. The user fills in the required fields (marked with an asterisk '* Layout fields').
4. The system validates the input data.
5. The system persists the patient's data into the database.
6. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 02: Edit Patient Data
1. The user selects the "Edit Patient" action for a specific record.
2. The system displays the form populated with the patient's current data.
3. The user modifies the desired fields.
4. The system validates the changes and persists the updated data.
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 03: Delete (Deactivate) Patient Record
* **Preconditions:** The patient must not have any appointment history recorded in the system.
1. The user selects the "Delete Patient" action for a specific record.
2. The system displays a confirmation prompt.
3. The user confirms the deletion.
4. The system **inactivates** the record (Logical Deletion).
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.