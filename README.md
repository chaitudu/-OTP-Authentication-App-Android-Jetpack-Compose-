# 🔐 OTP Authentication App (Android – Jetpack Compose)

This project is an Android application that demonstrates **OTP (One-Time Password) based authentication** using **Jetpack Compose**.  
The application focuses on **authentication logic, OTP expiry handling, resend limits, session management, and clean UI/UX**, without using any backend services.

This project is created for **academic submission, learning, and demonstration purposes**.

---

## 📌 Project Overview

The OTP Authentication App allows users to log in using a one-time password instead of a traditional password.  
The OTP is generated locally, validated with time constraints, and managed securely using proper state handling.

The goal of this project is to **understand how OTP authentication systems work internally** rather than relying on third-party services.

---

## 🎯 Project Objective

The objectives of this project are:

- To implement OTP-based authentication logic
- To understand OTP generation, validation, and expiry handling
- To design a modern UI using Jetpack Compose (Material 3)
- To apply MVVM architecture and state-driven UI
- To implement resend limits and session handling
- To avoid backend dependency and focus on core logic

---

## 🧠 Problem Statement

Password-based authentication systems have several drawbacks such as:
- Weak passwords
- Password reuse
- Poor user experience

This project addresses these issues by implementing **OTP-based authentication**, which:
- Eliminates password storage
- Improves security awareness
- Demonstrates time-based authentication
- Restricts misuse using expiry and resend limits

---

## 🛠️ Tech Stack

| Category | Technology |
|--------|-----------|
Programming Language | Kotlin |
UI Framework | Jetpack Compose |
Design System | Material 3 |
Architecture | MVVM (Model–View–ViewModel) |
State Management | ViewModel + Compose State |
Asynchronous Tasks | Kotlin Coroutines |
Logging | Timber |
Build Tool | Gradle |
IDE | Android Studio |

---

## 🏗️ Project Architecture


com.example.otpauthapp
│
├── ui
│ ├── LoginScreen.kt
│ ├── OtpScreen.kt
│ └── SessionScreen.kt
│
├── viewmodel
│ ├── AuthViewModel.kt
│ └── AuthState.kt
│
├── data
│ └── OtpManager.kt
│
├── analytics
│ └── AnalyticsLogger.kt
│
├── MainActivity.kt
└── MyApp.kt


---

## 🔄 Application Workflow

1. User enters email on the Login screen
2. OTP is generated locally
3. OTP expiry timer starts
4. User enters OTP on OTP screen
5. OTP is validated based on rules
6. On success → Session screen is shown
7. On failure or expiry → Resend or redirect to Login
   

---

## 🔐 OTP Logic and Expiry Handling

### OTP Generation
- A random **6-digit OTP** is generated

- OTP is stored temporarily in memory
- OTP is associated with a creation timestamp
- OTP validity is **60 seconds**

---

### OTP Expiry Handling
- Countdown timer is shown on OTP screen
- OTP becomes invalid after expiry
- Verification is disabled once expired
- User is prompted to resend OTP

---

### Resend OTP Logic
- OTP can be resent **maximum 3 times**
- Each resend generates a new OTP
- After 3 resends, the user is redirected to the Login screen

This prevents OTP abuse and mimics real-world authentication behavior.

---

## 📦 Data Structures Used and Why

### 1. MutableMap (HashMap)

MutableMap<String, OtpData>
Reason:

Fast lookup using email as key

Easy replacement of old OTP

Efficient in-memory storage


Purpose:
Stores OTP value
Stores creation time
Tracks OTP attempts
Keep data structured and readable

3. State Holder – AuthState
package com.example.otpauthapp.viewmodel

data class AuthState(
    val email: String = "",
    val otpSent: Boolean = false,
    val loggedIn: Boolean = false,
    val sessionStart: Long = 0L,
    val error: String? = null,
    val otpExpiryAt: Long = 0L,
    val resendCount: Int = 0
)

Reason:
Single source of truth
Makes UI reactive
Simplifies navigation

Follows MVVM principles

🔌 External SDK Used
🌲 Timber (Logging Library)
Why Timber was chosen:

Cleaner logging compared to Logcat

No need to manage log tags

Useful for debugging OTP flow

Lightweight and safe

No backend dependency

Usage in this project:

Logging OTP generation

Tracking authentication flow

Debugging session lifecycle

OTP is logged in Logcat using Timber only for demonstration purposes.

❌ Why Firebase Was Not Used
Firebase provides real OTP services, but it was not used because:

Backend integration was not required

Project focuses on logic understanding

Adds unnecessary complexity

Requires internet dependency

🤖 Use of GPT vs My Own Work
Where GPT Was Used
Understanding Jetpack Compose concepts

UI structuring ideas

Documentation formatting guidance

What I Understood and Implemented Myself
OTP generation and validation logic

OTP expiry handling

Resend attempt limitation

Session management logic

ViewModel and state handling

UI behavior based on state

Debugging and fixing errors

Integrating all modules together

I made sure I fully understood the logic before implementing it.

🎨 UI & UX Features
Material 3 card-based design

Clean and minimal layout

Countdown timer for OTP

Resend option after expiry

Clear error messages

Smooth navigation between screens

🚀 How to Run the Project
Open the project in Android Studio

Sync Gradle

Run the app on emulator or device

View OTP in Logcat (Timber logs)

⚠️ Limitations
OTP is not sent via Email or SMS

No backend or database used

OTP logging is for demo purposes only

🔮 Future Enhancements
Firebase Authentication

Real OTP via Email/SMS

Dark mode support

Circular countdown timer

Persistent login sessions

🎓 Conclusion
This project helped me understand OTP authentication systems, including expiry handling, resend limits, and session management.
It also strengthened my knowledge of Jetpack Compose, MVVM architecture, and state-driven UI development.
