# UC11 – Request Exams

This document describes the use case for requesting one or more medical exams (diagnostic tests) for a patient during a consultation within the Asclépio platform.

---

## 1. Brief Description
This use case allows a Doctor to search for exams in the system catalog, append them to a non-persistent list, view historical exam requests, and input medical report findings (laudos) for completed tests.

## 2. Actors
* **Doctor**

## 3. Preconditions
* The user must be authenticated with the **Doctor** profile.
* The exam to be requested must be previously stored in the system database.

## 4. Associated Interfaces
* **UI020** - Medical Consultation Screen - Exam Request Tab 
* **UI021** - Exam Request History Screen 

---

## 5. Flow of Events

### 5.1. Main Flow: Open Exam Request Workspace
1. The Doctor requests to order an exam within the consultation workspace.
2. The system checks if the Doctor has previously requested exams for this specific patient.
   * **If Yes:** The system retrieves and loads past records to display the exam history.
   * **If No:** The system continues the flow normally.
3. The system displays the form allowing new exams to be added.
4. The Doctor fills in the required details.
5. The Doctor saves the registered information.
6. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Add Exam to List
* **Preconditions:** The exam must exist in the system's pre-loaded database catalog.
1. The Doctor types all or part of the exam name or its TUSS registration number into the search field.
2. The Doctor clicks the "Add" button.
3. The system dynamically renders a new exam entry row on the screen in a **non-persistent state**.
4. The Doctor decides whether to append another exam:
   * **If Yes:** The flow loops back to step 1 of this Alternative Flow.
   * **If No:** The alternative flow ends.

#### Alternative Flow 02: Remove Exam from List
1. The Doctor selects the "Delete/Remove" action for a specific exam entry on the screen.
2. The system removes the row from the display interface in a **non-persistent state**.

#### Alternative Flow 03: Detail Exam Request History
* **Preconditions:** At least one exam request must have been successfully saved previously for this specific doctor-patient relationship.
1. The system displays a list of all exam requests saved in the system, including the current one if active.
2. The Doctor selects a specific historical request record.
3. The system displays the full details of the chosen request, providing options to print the order form or view the medical report.

#### Alternative Flow 04: Input Exam Report Finding (Laudo)
* **Preconditions:** At least one exam request must have been successfully saved previously for this specific doctor-patient relationship.
1. The system displays a list of all saved exam requests.
2. The Doctor selects a specific exam request from the list.
3. The system displays its details.
4. The Doctor selects a specific exam and clicks the "Input Report" (Informar Laudo) button.
5. The system displays the report data entry form.
6. The Doctor fills in the text findings and clicks the "Save" button.