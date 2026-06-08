# UC02 – Manage Doctors

This document describes the use case for managing healthcare professional (doctor) records within the Asclépio platform.

---

## 1. Brief Description
This use case allows the Administrator to manage the lifecycle of medical staff records, including registering new doctors, searching, updating, and deactivating profiles.

## 2. Actors
* **Administrator** 

## 3. Preconditions
* The user must be authenticated with the **Administrator** profile.

## 4. Associated Interfaces
* **UI009** - Manage Doctors Screen 
* **UI006** - Basic Data Registration Tab 
* **UI010** - Professional Data Registration Tab 

---

## 5. Flow of Events

### 5.1. Main Flow: View Registered Doctors
1. The Administrator requests to manage doctor records.
2. The system retrieves and displays a list of all doctors currently registered in the platform.
3. The Administrator selects an action (Register New, Edit, or Delete).
4. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Register New Doctor
* **Preconditions:** The doctor's Tax ID (CPF) must not exist in the database.
1. The Administrator selects the "New Doctor" action.
2. The system displays the registration form containing basic and professional data fields.
3. The Administrator fills in the required fields (marked with an asterisk '*').
4. The system validates the input data.
5. The system persists the doctor's data into the database.
6. The system automatically provisions a new system user account with the following default credentials:
   * **Username:** Doctor's Tax ID (CPF) 
   * **Password:** `Clinica2019` 
7. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 02: Edit Doctor Data
1. The Administrator selects the "Edit Doctor" action for a specific record.
2. The system displays the form populated with the doctor's current data.
3. The Administrator modifies the desired fields.
4. The system validates the changes and persists the updated data.
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 03: Delete (Deactivate) Doctor Record
* **Preconditions:** The doctor must not have any appointments scheduled in their history.
1. The Administrator selects the "Delete Doctor" action for a specific record.
2. The system displays a confirmation prompt.
3. The Administrator confirms the deletion.
4. The system **inactivates** the record (Logical Deletion).
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.