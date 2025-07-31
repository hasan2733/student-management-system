# Student Management System

This is a simple **console-based Java application** for managing student information.  
It is designed for **admission officers** to securely register, log in, and manage student records.

---

## 📌 **Features**

- **Officer Registration & Login**
  - Only admission officers can access the system.
  - Officer credentials are stored in a file.
  - Validates username and password before access.

- **Add New Student**
  - Officers can add student details.
  - Checks for **duplicate student IDs** before saving.
  - Validates name, program, password, batch, and CGPA.

- **View Student by ID**
  - Officers can search student info using ID.
  - Displays student details **except password**.

- **Assign Courses**
  - Officers can assign multiple courses to a student.
  - Stores course information linked by student ID.

- **View Assigned Courses**
  - Search and view all courses assigned to a student.

- **Data Persistence**
  - Uses **RandomAccessFile** to store and retrieve data from `student.txt` and `course.txt`.

---

## 📁 **Files**

- **`Student.java`** – Defines the `Student` class, with validation logic and display methods.
- **`Course.java`** – Defines the `Course` class, stores student ID and course name.
- **`AdmissionOfficer.java`** – Handles officer registration and login validation.
- **`StudentManagementSystem.java`** – The main system logic for adding, searching, assigning, and viewing.
- **`student.txt`** – Stores student information.
- **`course.txt`** – Stores course assignments.
- **`officer.txt`** – Stores officer usernames and passwords.

---

## 🚀 **How to Run**

1. **Compile all Java files**:
   ```bash
   javac *.java
