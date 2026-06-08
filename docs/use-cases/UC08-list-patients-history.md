# UC08 – List Patients History

This document describes the use case for allowing a Doctor to view the history of consultations they have previously performed within the Asclépio platform.

---

## 1. Brief Description
This use case enables users with the Doctor profile to view a comprehensive list of patients they have already treated, allowing them to access, review, or print historical consultation records.

## 2. Actors
* **Doctor**

## 3. Preconditions
* The user must be authenticated with the **Doctor** profile.

## 4. Associated Interfaces
* **UI005** - Manage Person Screen

---

## 5. Flow of Events

### 5.1. Main Flow: View Consultation History
1. The Doctor requests to view their consultation history.
2. The system retrieves and displays a list of all patients who have already been treated by the logged-in Doctor.
3. The Doctor selects a specific patient from the list.
4. The system displays the patient's full consultation history.
5. The system provides options to view details or print the saved records.
6. The use case ends.