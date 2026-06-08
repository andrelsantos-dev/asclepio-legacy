# UC06 – Manage Medications

This document describes the use case for managing medication records within the Asclépio platform.

---

## 1. Brief Description
This use case allows the Administrator to manage the catalog of medications that can be prescribed within the system, including creating new entries, querying existing ones, editing details, and deleting records.

## 2. Actors
* **Administrator**

## 3. Preconditions
* The user must be authenticated with the **Administrator** profile.

## 4. Associated Interfaces
* **UI003** - Manage Medications Screen
* **UI004** - Medication Registration Screen

---

## 5. Flow of Events

### 5.1. Main Flow: View Registered Medications
1. The Administrator requests to manage the medication catalog.
2. The system retrieves and displays a list of all medications currently registered in the platform.
3. The Administrator selects an action (Register New, Edit, or Delete).
4. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Register New Medication
1. The Administrator selects the "New Medication" action.
2. The system displays the registration form.
3. The Administrator fills in the medication details (Generic Name, Brand Name, and Manufacturer).
4. The system validates the input data.
5. The system persists the medication data into the database.
6. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 02: Edit Medication Data
1. The Administrator selects the "Edit Medication" action for a specific record.
2. The system displays the form populated with the medication's current details.
3. The Administrator modifies the desired fields.
4. The system validates the changes and persists the updated data.
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.

#### Alternative Flow 03: Delete Medication Record
1. The Administrator selects the "Delete Medication" action for a specific record.
2. The system displays a confirmation prompt.
3. The Administrator confirms the deletion.
4. The system processes the removal. *(Note: If the medication is already tied to any prescription history, the system performs a logical deletion instead of a physical one).*
5. The system displays a success confirmation message and redirects back to step 2 of the Main Flow.