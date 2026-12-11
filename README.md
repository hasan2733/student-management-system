<p align="center"><img src="docs/banner.svg" alt="Student Management System banner" width="100%"></p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17%2B-065F46">
  <img alt="Storage" src="https://img.shields.io/badge/storage-flat--file-F59E0B">
  <img alt="Security" src="https://img.shields.io/badge/passwords-PBKDF2-34D399">
  <img alt="License" src="https://img.shields.io/badge/license-MIT-blue">
</p>

# Student Management System

A console-based Java application for **admission officers** to register, log in, and manage student records and course assignments — upgraded to a premium, validated, secure, downloadable build while keeping its original flat-file (`RandomAccessFile`) design.

<p align="center"><img src="images/ai-generated-student-system-illustration.svg" alt="AI-generated illustration of the Student Management System console" width="640"></p>
<p align="center"><em>AI-generated illustration — not a real screenshot.</em></p>

## Download

Grab the ready-to-run bundle from the **[latest-demo release](https://github.com/hasan2733/student-management-system/releases/tag/latest-demo)**, unzip it, and run:

```bash
java -jar student-management-system.jar
```

(Requires a Java 17+ runtime. Demo data files are included; register your own officer account on first run.)

## Features

- **Officer portal** — register and log in; usernames are unique (case-insensitive)
- **Secure passwords** — PBKDF2-HMAC-SHA256 with a random salt; never stored in plain text (legacy plain-text records still log in so old accounts keep working)
- **Add students** with full validation: positive unique ID, letters-only name, program, password rules, batch, and CGPA 0.00–4.00 — invalid records are rejected with a clear reason, never half-saved
- **View student by ID** (password is never displayed)
- **List all students** as a table with total count and average CGPA
- **Assign courses** — only to existing students, duplicates (any casing) are rejected
- **View assigned courses** by student ID
- **Robust files** — blank, comment, and malformed rows are skipped instead of crashing the app

## How it works

```mermaid
flowchart LR
    A[Officer Portal] -->|Register / Login| B[Student Menu]
    B --> C[Add / View / List Students]
    B --> D[Assign / View Courses]
    C --> E[(student.txt)]
    D --> F[(course.txt)]
    A --> G[(officer.txt)]
```

| File | Format |
| --- | --- |
| `officer.txt` | `username,pbkdf2$iterations$salt$hash` |
| `student.txt` | `id,name,program,storedPassword,batch,cgpa` |
| `course.txt` | `studentId,courseName` |

The committed `.txt` files contain **demo data only**. Real credentials must never be committed — anything in git history is public and must be rotated.

## Run from source

Requires JDK 17+.

```bash
git clone https://github.com/hasan2733/student-management-system.git
cd student-management-system
javac -d out src/*.java
java -cp out Main
```

Run the tests:

```bash
javac -d out src/*.java tests/*.java
java -cp out SystemTest
```

## Project structure

```text
src/Main.java                      Officer portal + menu
src/StudentManagementSystem.java   Student/course operations
src/Student.java                   Student record + validation
src/Course.java                    Course assignment record
src/AdmissionOfficer.java          Officer registration/login
src/Passwords.java                 PBKDF2 hashing + legacy verification
tests/SystemTest.java              Assertion-based tests
student.txt / course.txt / officer.txt   Demo data (no real credentials)
```

## Author

**Abid Hasan** — CSE, Southeast University
[Portfolio](https://abidhasan27.me) · [GitHub](https://github.com/hasan2733) · [LinkedIn](https://www.linkedin.com/in/abid-hasan-592083282)
