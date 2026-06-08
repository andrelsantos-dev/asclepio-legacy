# User Interface Specification - Asclépio

This document catalogs and specifies the fields, elements, and layouts of the user interfaces (UI) within the Asclépio platform.

---

## 1. Authentication Component

### UI001 – Login Screen
This screen allows registered users to input their credentials to authenticate and gain access to the system workspace.

#### Layout Mockup
![UI001 – Login Screen](assets/ui-screenshots/ui001-login.png)

#### Form Fields & Elements
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-001** | Input Text | Username (CPF) | Yes | String (Numeric Only) | Accepts the user's Tax ID (CPF). Must validate format. |
| **FLD-002** | Input Password | Password | Yes | Alphanumeric | Accepts the user's secret credentials. Hidden characters. |
| **BTN-001** | Button | Login | - | Action | Triggers credential validation and starts user session. |
| **LNK-001** | Hyperlink | Forgot Password? | - | Navigation | Redirects the user to the Password Reset Screen (UI002). |

---

### UI002 – Password Reset Screen
This interface enables users who forgot their credentials to request a temporary access token or password reset link.

#### Layout Mockup
![UI002 – Password Reset Screen](assets/ui-screenshots/ui002-reset-password.png)

#### Form Fields & Elements
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-003** | Input Text | Registered Email | Yes | Email Format | Accepts the email address bound to the user's account. |
| **BTN-002** | Button | Send Reset Link | - | Action | Triggers a system email notification with recovery instructions. |
| **LNK-002** | Hyperlink | Back to Login | - | Navigation | Returns the user to the main Login Screen (UI001). |

---

## 2. Core Management & Registration Components

### UI003 – Manage Medications Screen
Provides the interface to list, search, and initiate actions for the clinic's medication catalog.

#### Layout Mockup
![UI003 – Manage Medications Screen](assets/ui-screenshots/ui003-manage-medications.png)

#### Elements & Grid Columns
| Element ID | Component Type | Label / Name | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :--- | :--- |
| **BTN-003** | Button | New Medication | Action | Redirects to the Medication Registration Screen (UI004). |
| **FLD-004** | Input Search | Search Medication | String | Filters the medication list dynamically by name or manufacturer. |
| **GRD-001** | Data Grid | Medication List | Table | Displays columns: Generic Name, Brand Name, Manufacturer. Includes "Edit" and "Delete" action icons for each row. |

---

### UI004 – Medication Registration Screen
The form screen used to insert or update specific medication details.

#### Layout Mockup
![UI004 – Medication Registration Screen](assets/ui-screenshots/ui004-register-medication.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-005** | Input Text | Generic Name | Yes | String | Accepts the active ingredient/generic name. |
| **FLD-006** | Input Text | Brand Name | Yes | String | Accepts the commercial/factory name of the medication. |
| **FLD-007** | Input Text | Manufacturer | Yes | String | Accepts the laboratory or pharmaceutical company name. |
| **BTN-004** | Button | Save | - | Action | Validates fields and persists data to the catalog database. |
| **BTN-005** | Button | Cancel | - | Action | Discards inputs and returns to the Medication List (UI003). |

---

### UI005 – Manage Person Screen
A centralized landing workspace wrapper used to list and filter Patients, Administrators, and Receptionists before modifying their data.

#### Layout Mockup
![UI005 – Manage Person Screen](assets/ui-screenshots/ui005-manage-person.png)

#### Elements & Grid Columns
| Element ID | Component Type | Label / Name | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :--- | :--- |
| **BTN-006** | Button | Add New | Action | Opens the form wizard containing UI006 and UI007 tabs. |
| **FLD-008** | Input Search | Search Reference | String | Filters the person registry by Name or Tax ID (CPF). |
| **GRD-002** | Data Grid | Person Directory | Table | Displays core columns: Full Name, CPF, Phone, and Status (Active/Inactive). Includes context actions based on the entity type. |

---

### UI006 – Basic Data Tab (Reused Form Component)
The initial sub-tab integrated into all human resources forms (Patients, Doctors, Admins, Receptionists) to capture core profile criteria.

#### Layout Mockup
![UI006 – Basic Data Tab](assets/ui-screenshots/ui006-basic-data-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-009** | Input Text | Full Name | Yes | String | Accepts the complete legal name. |
| **FLD-010** | Input Text | Tax ID (CPF) | Yes | 000.000.000-00 | Unique identification. Must validate CPF mathematical checksum. |
| **FLD-011** | Input Date | Date of Birth | Yes | DD/MM/YYYY | Standard calendar picker selector. |
| **FLD-012** | Input Text | Phone Number | Yes | (81) 90000-0000 | Contact number with regional area code. |
| **FLD-013** | Input Text | Email Address| Yes | Email Format | Primary digital contact communication channel. |

---

### UI007 – Address Tab (Reused Form Component)
The second step sub-tab wrapper mapped inside the registration flow to collect location metadata.

#### Layout Mockup
![UI007 – Address Tab](assets/ui-screenshots/ui007-address-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-014** | Input Text | Postal Code (CEP)| Yes | 00000-000 | Triggers an API lookup (e.g., ViaCEP) to autofill address rows. |
| **FLD-015** | Input Text | Street Address | Yes | String | Public road/street name mapping. |
| **FLD-016** | Input Text | Number | Yes | Numeric / Alphanumeric | Building/house location descriptor number. |
| **FLD-017** | Input Text | Neighborhood | Yes | String | City district/neighborhood name. |
| **FLD-018** | Input Text | City | Yes | String | Name of the municipality. |
| **FLD-019** | Select Dropdown| State | Yes | 2-Letter ISO (UF) | Fixed dropdown options covering Brazilian federal states (e.g., PE, MG). |

---

### UI008 – Patient Health Insurance Tab
A specialized, conditional sub-tab displayed **exclusively** when managing Patient profiles to attach insurance policy coverage data.

#### Layout Mockup
![UI008 – Patient Health Insurance Tab](assets/ui-screenshots/ui008-health-insurance-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-020** | Input Text | Insurance Provider| Yes | String | Corporate name of the medical health plan (e.g., Unimed, Amil). |
| **FLD-021** | Input Text | Card Number | Yes | Numeric String | Patient's unique operational health plan policy identifier. |
| **FLD-022** | Input Date | Expiration Date | Yes | DD/MM/YYYY | Validation deadline for insurance coverage. |

---

## 3. Medical Staff & Calendar Management Components

### UI009 – Manage Doctors Screen
The primary dashboard used to display registered doctors and initiate new profiles. It embeds tabs UI006 and UI007 for basic/address data entry.

#### Layout Mockup
![UI009 – Manage Doctors Screen](assets/ui-screenshots/ui009-manage-doctors.png)

#### Elements & Grid Columns
| Element ID | Component Type | Label / Name | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :--- | :--- |
| **BTN-007** | Button | New Doctor | Action | Displays the multi-tab creation wizard. |
| **FLD-023** | Input Search | Search Doctor | String | Dynamically filters the grid by doctor name or specialization. |
| **GRD-003** | Data Grid | Medical Staff List | Table | Displays columns: Name, CRM, Specialization, and Status. Contains quick-action buttons for "Edit" and "Delete". |

---

### UI010 – Professional Data Tab
A specialized, context-aware form sub-tab activated **only** inside the doctor registration wizard to store medical licensing credentials.

#### Layout Mockup
![UI010 – Professional Data Tab](assets/ui-screenshots/ui010-professional-data-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-024** | Input Text | Medical License (CRM) | Yes | Numeric / String | Captures the doctor's regional medical council registration number. |
| **FLD-025** | Select Dropdown| Specialization | Yes | Dropdown List | Pre-populated medical specialties (e.g., Pediatrics, Cardiology). |

---

### UI011 / UI012 / UI013 – Manage Schedule Screen (Calendar Workspace)
The main application interactive calendar engine. It switches layout dynamically between Monthly, Weekly, and Daily view presets depending on active filters or roles.

#### Layout Mockups
* ![UI011 – Monthly View](assets/ui-screenshots/ui011-monthly-view.png)
* ![UI012 – Weekly View](assets/ui-screenshots/ui012-weekly-view.png)
* ![UI013 – Daily View](assets/ui-screenshots/ui013-daily-view.png)

#### Core Calendar Interactive Elements
| Element ID | Component Type | Label / Name | Action / Event Trigger |
| :--- | :--- | :--- | :--- |
| **BTN-008** | Button Toggle | Month / Week / Day | Adjusts the main calendar layout perspective state instantly. |
| **FLD-026** | Select Dropdown| Doctor Filter | Filters the grid view context to display a specific doctor's calendar (Disabled for Doctor profile). |
| **CAL-001** | Calendar Grid | Time Grid Layout | Clicking an active, future empty cell opens the Booking Popup Window (**UI014**). Clicking an occupied booking row opens **UI015**. |

---

### UI014 – Add Booking Popup Window
A modal window overlay triggered by clicking empty calendar intervals to create or block time slots.

#### Layout Mockup
![UI014 – Add Booking Popup Window](assets/ui-screenshots/ui014-add-booking-popup.png)

#### Form Fields & Elements
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **CHK-001** | Checkbox/Toggle| Block Schedule? | No | Boolean | If checked, blocks the time slot for personal/administrative leave and disables patient lookup fields. |
| **FLD-027** | Auto-complete | Select Patient | Conditional| Object Lookup | Asynchronous search to find and link a registered patient (Required if CHK-001 is unchecked). |
| **FLD-028** | Input Time | Start Time | Yes | HH:MM | Lower boundary time limit for the slot. |
| **FLD-029** | Input Time | End Time | Yes | HH:MM | Upper boundary time limit for the slot. |
| **BTN-009** | Button | Confirm Booking | - | Action | Commits reservation rules, checks overrides, and updates the calendar view. |

---

### UI015 – Booking Details Popup Window
A contextual read-only or update modal prompted when an existing calendar event box is selected.

#### Layout Mockup
![UI015 – Booking Details Popup Window](assets/ui-screenshots/ui015-booking-details-popup.png)

#### Interactive Elements
| Element ID | Component Type | Label / Name | Context Condition | Action Triggered |
| :--- | :--- | :--- | :--- | :--- |
| **BTN-010** | Button | Cancel Appointment | Active Reservation | Triggers Alternative Flow 02 on UC07 (Deletes booking). |
| **BTN-011** | Button | Start Consultation | Active Reservation + User is Doctor | Redirects UI context straight into the Consultation Workspace (**UI016**). |

---

## 4. Medical Consultation & Clinical Records Components

### UI016 – Medical Consultation Screen - Anamnesis Tab
The workspace where the Doctor records the patient's long-term medical history, chronic conditions, and background health status.

#### Layout Mockup
![UI016 – Anamnesis Tab](assets/ui-screenshots/ui016-anamnesis-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-030** | Text Area | Clinical Background | Yes | Text String | Text workspace to capture chronic conditions, past surgeries, and allergies. |
| **BTN-012** | Button | Save Anamnesis | - | Action | Persists the baseline medical history to the patient's record. |

---

### UI017 – Medical Consultation Screen - Consultation Tab
The form tab used during the active session to document current symptoms, physical exam notes, and the primary diagnostic hypothesis.

#### Layout Mockup
![UI017 – Consultation Tab](assets/ui-screenshots/ui017-consultation-tab.png)

#### Form Fields
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Validation |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-031** | Text Area | Current Symptoms | Yes | Text String | Description of the patient's primary complaints and active symptoms. |
| **FLD-032** | Text Area | Clinical Assessment | Yes | Text String | Notes from the physical examination and vital signs checks. |
| **FLD-033** | Text Area | Diagnostic Hypothesis | Yes | Text String | The tentative or confirmed diagnosis determined during the visit. |
| **BTN-013** | Button | Save Consultation | - | Action | Persists the active session clinical notes into the database. |

---

### UI018 – Medical Consultation Screen - Prescription Tab
The interface used to build an active patient medication order by searching and adding entries dynamically.

#### Layout Mockup
![UI018 – Prescription Tab](assets/ui-screenshots/ui018-prescription-tab.png)

#### Form Fields & Elements
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-034** | Auto-complete | Search Medication | Yes | Object Lookup | Asynchronous lookup inside the pre-registered medication catalog. |
| **FLD-035** | Text Area | Dosage & Instructions | Yes | Text String | Specific posology guidelines (e.g., "Take 1 tablet every 8 hours"). |
| **BTN-014** | Button | Add to Prescription | - | Action | Appends the medication and dosage rows into a **non-persistent grid**. |
| **GRD-004** | Data Grid | Current Items List | - | Table | Displays medications staged to be saved. Includes a "Remove" row action. |
| **BTN-015** | Button | Save Prescription | - | Action | Commits the whole list and instruction set into a formal medical prescription. |

---

### UI019 – Prescription History Screen
A historical, read-only audit log workspace displaying previous medical prescriptions issued to the patient.

#### Layout Mockup
![UI019 – Prescription History Screen](assets/ui-screenshots/ui019-prescription-history.png)

#### Elements & Grid Columns
| Element ID | Component Type | Label / Name | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :--- | :--- |
| **GRD-005** | Data Grid | Past Prescriptions | Table | Chronological grid displaying: Date, Issuing Doctor, and Summary of items. Clicking a row expands data or triggers a "Print" layout option. |

---

### UI020 – Medical Consultation Screen - Exam Request Tab
The workspace layout used to select, stage, and order diagnostic laboratory or imaging tests for the patient.

#### Layout Mockup
![UI020 – Exam Request Tab](assets/ui-screenshots/ui020-exam-request-tab.png)

#### Form Fields & Elements
| Element ID | Component Type | Label / Name | Required | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :---: | :--- | :--- |
| **FLD-036** | Auto-complete | Search Exam (TUSS) | Yes | Object Lookup | Dynamic search across pre-loaded exam protocols using TUSS indexes. |
| **BTN-016** | Button | Add to Request List | - | Action | Appends the selected diagnostic test into a **non-persistent grid**. |
| **GRD-006** | Data Grid | Requested Exams | - | Table | Staging grid displaying selected tests. Contains individual "Remove" icons. |
| **BTN-017** | Button | Save Exam Request | - | Action | Validates the collection list and saves the official medical order. |

---

### UI021 – Exam Request History Screen
The interface that displays all historical exam requests. It allows the Doctor to track pending items and input medical report findings (*laudos*).

#### Layout Mockup
![UI021 – Exam Request History Screen](assets/ui-screenshots/ui021-exam-history.png)

#### Elements & Columns
| Element ID | Component Type | Label / Name | Data Type / Format | Description / Action |
| :--- | :--- | :--- | :--- | :--- |
| **GRD-007** | Data Grid | Comprehensive Exam Logs| Table | Columns: Request Date, Exam Name, Status (Pending / Completed). |
| **BTN-018** | Button | Input Report | Context Action | Visible only if status is "Pending". Opens a modal to input clinical findings (*laudo*). |
| **BTN-019** | Button | View Details / Print | Context Action | Opens a printable version of the issued exam request or completed report. |