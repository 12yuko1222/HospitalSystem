# 🏥 Al-Jumhouri Hospital Management System 🇮🇶

An integrated management software built using **Java** to streamline patient data handling, medical triage, and department classification, utilizing a flexible **JSON** data backbone.

---

## 🚀 About the Project
This system is engineered to optimize the patient triage process in large-scale hospitals. The application dynamically reads, parses, and analyzes patient records to provide instant alerts and prioritization for critical medical cases.

---

## 🛠️ Tech Stack

- **Language:** Java (JDK 21)
- **External Libraries:** Google `Gson` (for advanced JSON parsing and processing)
- **Data Format:** JSON
- **IDE:** IntelliJ IDEA

---

## 📋 Core Features

- **Automated Data Loading:** Seamlessly reads patient data from `Patients.json` and maps it into Java Objects.
- **Triage & Priority System:** Automatically flags emergency cases (**Priority 1**) to grant them immediate precedence in the dashboard.
- **Department Categorization:** Dynamically groups and displays patient lists based on medical specialties (e.g., ER, Internal Medicine).
- **Full Arabic Support:** Both the system data and output interface natively support Arabic to perfectly suit local hospital environments.

---

## 🏗️ OOP Structure & Architecture

The project strictly adheres to Object-Oriented Programming (OOP) best practices:
- **Encapsulation:** Protects sensitive patient metrics using `private fields` paired with strict `Getters/Setters`.
- **Abstraction:** Models patient entities based on precise medical attributes (`ID`, `Name`, `Age`, `Condition`).
- **Exception Handling:** Robust try-catch blocks to handle missing file errors (`FileNotFoundException`), ensuring maximum application uptime.

---

## 💻 Getting Started

To run this project locally, follow these steps:

### 1. External Libraries
Ensure that the `gson-2.10.1.jar` library is added to your project's **External Libraries / Classpath**.

### 2. Database Setup
Make sure the `Patients.json` file is located in the root directory of your project.

### 3. Execution
Run the `Main.java` class to start the application.

---
**Developed by:** [Yuko & Bint Al-Huda]
