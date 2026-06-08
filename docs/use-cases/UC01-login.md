# UC01 – System Login

This document describes the use case for user authentication within the Asclépio platform.

---

## 1. Brief Description
This use case specifies the steps required for a registered user to securely authenticate and access the system features based on their profile.

## 2. Actors
* **All Registered Profiles:** Administrator, Doctor, and Receptionist.

## 3. Preconditions
* The user must be previously registered in the system database.

## 4. Associated Interfaces
* **UI001** - Login Screen 
* **UI002** - Password Reset Screen 

---

## 5. Flow of Events

### 5.1. Main Flow: Authenticate User
1. The user requests to log in to the system.
2. The system displays the authentication credentials form.
3. The user inputs their access credentials (Username/CPF and Password).
4. The system validates the credentials against the database.
5. The system starts a secure session and displays the home dashboard tailored to the user's profile.
6. The use case ends.

---

### 5.2. Alternative Flows

#### Alternative Flow 01: System Logout
* **Preconditions:** The user must be successfully logged into the system.
1. The user selects the "Logout" / "Sign Out" option.
2. The system terminates the active user session and clears session tokens (JWT).
3. The system redirects the user back to step 1 of the Main Flow (Login Screen).

#### Alternative Flow 02: Change Password
* **Preconditions:** The user must be successfully logged into the system.
1. The user selects the "Change Password" option.
2. The system displays the password modification form.
3. The user inputs their current password, the new password, and confirms the new password.
4. The system validates the current password and checks if the new password meets security requirements.
5. The system updates the password, terminates the active session, and redirects the user to step 1 of the Main Flow (Login Screen).