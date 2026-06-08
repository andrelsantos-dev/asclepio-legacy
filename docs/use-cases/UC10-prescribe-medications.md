# UC10 – Prescribe Medications

This document describes the use case for prescribing one or more medications to a patient during a medical consultation within the Asclépio platform.

---

## 1. Brief Description
This use case allows a Doctor to search for medications in the system catalog, add them to a non-persistent list in the care interface, define posology/dosages, and review past prescription histories for the patient.

## 2. Actors
* **Doctor**

## 3. Preconditions
* The user must be authenticated with the **Doctor** profile.
* An active booking/reservation for the patient must already exist in the system schedule.

## 4. Associated Interfaces
* **UI018** - Medical Consultation Screen - Prescription Tab 
* **UI019** - Prescription History Screen 

---

## 5. Flow of Events

### 5.1. Main Flow: Open Prescription Workspace
1. The Doctor requests to prescribe a medication within the consultation workspace.
2. The system checks if the Doctor has previously prescribed medications to this specific patient.
   * **If Yes:** The system retrieves and loads the past data to display the prescription history.
   * **If No:** The system continues the flow normally.
3. The system displays the form allowing new medications to be added.
4. The Doctor fills in the required prescription details.
5. The Doctor saves the registered information.
6. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Add Medication to List
1. The Doctor types all or part of the medication's generic or brand name into the search field.
2. The Doctor clicks the "Add" button.
3. The system dynamically renders a new medication entry row on the screen in a **non-persistent state** (not yet saved to the database).
4. The Doctor fills in the usage details (dosage, frequency, and total quantity) for the selected medication.
5. The Doctor chooses whether to add another medication:
   * **If Yes:** The flow loops back to step 1 of this Alternative Flow.
   * **If No:** The alternative flow ends.

#### Alternative Flow 02: Remove Medication from List
1. The Doctor selects the "Delete/Remove" action for a specific medication entry on the screen.
2. The system removes the row from the display interface in a **non-persistent state**.

#### Alternative Flow 03: Detail Prescription History
* **Preconditions:** At least one prescription must have been successfully saved previously for this specific doctor-patient relationship.
1. The system displays a list of all prescriptions saved in the system, including the current one if the user completed step 5 of the Main Flow.
2. The Doctor selects a specific historical prescription record.
3. The system displays the full details of the chosen prescription and provides an option to print it.