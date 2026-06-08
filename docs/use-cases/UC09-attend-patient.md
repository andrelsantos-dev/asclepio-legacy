# UC09 – Attend Patient

This document describes the use case for executing a medical consultation and documenting patient care within the Asclépio platform.

---

## 1. Brief Description
This use case guides the Doctor through the consultation process, enabling the registration of clinical data across specialized tabs, such as anamnesis, core consultation details, prescriptions, and exam requests.

## 2. Actors
* **Doctor**

## 3. Preconditions
* The user must be authenticated with the **Doctor** profile.
* An active booking/reservation for the patient must already exist in the system schedule.

## 4. Associated Interfaces
* **UI016** - Medical Consultation Screen - Anamnesis Tab 
* **UI017** - Medical Consultation Screen - Consultation Tab 
* **UI018** - Medical Consultation Screen - Prescription Tab 
* **UI019** - Prescription History Screen 
* **UI020** - Medical Consultation Screen - Exam Request Tab 
* **UI021** - Exam Request History Screen 

---

## 5. Flow of Events

### 5.1. Main Flow: Conduct Medical Consultation
1. The Doctor requests to start a patient consultation from the active schedule booking.
2. The system checks if this specific consultation has been previously initiated.
   * **If Yes:** The system retrieves and loads the existing data for editing.
   * **If No:** The system initializes a brand-new consultation record.
3. The system displays the medical care form organized into the following tabs :
   * **Anamnesis:** Chronic medical history specific to the doctor-patient relationship.
   * **Consultation:** Core notes and symptoms regarding the current appointment.
   * **Prescription:** Space to issue medication orders *(Triggers **UC10 – Prescribe Medications**)* .
   * **Exam Request:** Space to order diagnostic tests *(Triggers **UC11 – Request Exams**)*.
4. The Doctor fills in the clinical data within the desired sections.
5. The Doctor saves the information for each completed tab.
6. The use case ends.