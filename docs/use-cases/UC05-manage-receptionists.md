# UC05 – Manage Receptionists

This document describes the use case for managing system receptionist records within the Asclépio platform.

---

## 1. Brief Description
This use case allows the Administrator to manage the lifecycle of receptionist records, including registering new receptionists, searching, editing, and deactivating profiles.

## 2. Actors
* **Administrator** 

## 3. Preconditions
* The user must be authenticated with the **Administrator** profile.

## 4. Associated Interfaces
* **UI005** - Manage Person Screen 
* **UI006** - Basic Data Registration Tab 
* **UI007** - Address Registration Tab 

---

## 5. Flow of Events

### 5.1. Main Flow: View Registered Receptionists
1. The Administrator requests to manage receptionist records.
2. The system retrieves and displays a list of all receptionists currently registered in the platform.
3. The Administrator selects an action (Register New, Edit, or Delete).
4. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Register New Receptionist
* **Preconditions:** The receptionist's Tax ID (CPF) must not exist in the database.
1. The Administrator selects the "New Receptionist" action.
2. The system displays the registration form containing basic data and address fields.
3. The Administrator fills in the required fields (marked with an asterisk '*').
4. The system validates the input data.
5. The system persists the receptionist's data into the database.
6. The system automatically provisions a new system user account with the following default credentials:
   * **Username:** Receptionist's Tax ID (CPF) 
   * **Password:** `Clinica2019` 
7. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 02: Edit Receptionist Data
1. The Administrator selects the "Edit Receptionist" action for a specific record.
2. The system displays the form populated with the receptionist's current data.
3. The Administrator modifies the desired fields.
4. The system validates the changes and persists the updated data.
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 03: Delete (Deactivate) Receptionist Record
1. The Administrator selects the "Delete Receptionist" action for a specific record.
2. The system displays a confirmation prompt.
3. The Administrator confirms the deletion.
4. The system **inactivates** the record (Logical Deletion).
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.