# UC07 – Manage Schedule

This document describes the use case for managing medical appointment schedules and setting up available open time slots within the Asclépio platform.

---

## 1. Brief Description
This use case allows users to manage medical calendars, block off time slots for specific doctors, and handle appointment bookings, routing the view automatically based on the logged-in user's profile.

## 2. Actors
* **Administrator**
* **Doctor**
* **Receptionist**

## 3. Preconditions
* The user must be successfully authenticated and logged into the system.

## 4. Associated Interfaces
* **UI011** - Manage Schedule Screen – Monthly View
* **UI012** - Manage Schedule Screen – Weekly View
* **UI013** - Manage Schedule Screen – Daily View
* **UI014** - Add Booking Popup Window
* **UI015** - Booking Details Popup Window

---

## 5. Flow of Events

### 5.1. Main Flow: View Schedule
1. The user requests to manage the medical schedule.
2. The system checks if the logged-in user has a **Doctor** profile.
   * **If Yes:** The system automatically sets the active doctor as the logged-in doctor and skips directly to step 6.
   * **If No:** The system continues to the next step.
3. The system displays a list of all doctors registered in the system.
4. The user selects a doctor from the list.
5. The system sets the chosen doctor as the active doctor for the calendar view.
6. The system opens the calendar screen according to the user's profile:
   * **Doctor Profile:** Defaults to **Weekly View**.
   * **Other Profiles (Admin/Receptionist):** Defaults to **Monthly View**.
7. The user navigates to the desired day.
8. The user selects one of the available scheduling actions.
9. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: Add New Booking / Appointment
* **Preconditions:** The selected time slot must be later than the current system time.
1. The user selects an empty/open time slot on the schedule.
2. The system displays a form to add a new reservation.
3. The system checks if the "Block Schedule" (Bloqueio de Horário) toggle/indicator is selected.
   * **If Active (Time Block):** The system enables the Start Time and End Time fields to mark the time slot as unavailable.
   * **If Inactive (Patient Appointment):** The system disables the standalone block times and enables the Patient Selection field.
4. The user fills in the required data and confirms.
5. The system validates and persists the booking data.
6. The system displays a success confirmation message and redirects the user back to step 6 of the Main Flow.

#### Alternative Flow 02: Cancel Booking / Appointment
* **Preconditions:** The medical consultation linked to this event must not have been started yet.
1. The user selects the "Cancel Booking" action for an existing event.
2. The system displays a confirmation prompt.
3. The user confirms the cancellation.
4. The system deletes the booking data.
5. The system displays a success confirmation message and redirects the user back to step 6 of the Main Flow.

#### Alternative Flow 03: Start Medical Consultation
* **Preconditions:** The logged-in user must have the **Doctor** profile.
1. The user selects an active booking and chooses the "Start Medical Consultation" action.
2. The system redirects the Doctor to the medical care workspace. *(Triggers **UC09 – Attend Patient**).*