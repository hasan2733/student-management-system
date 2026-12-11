import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Core operations over the flat-file store ({@code student.txt} and
 * {@code course.txt}, RandomAccessFile based, as in the original project).
 */
public class StudentManagementSystem {
    static final String STUDENT_FILE = "student.txt";
    static final String COURSE_FILE = "course.txt";

    private final Scanner sc = new Scanner(System.in);

    void addStudent() {
        int id = readInt("Enter Student ID : ");
        if (id <= 0) {
            System.out.println("Invalid ID.");
            return;
        }
        if (findStudent(id) != null) {
            System.out.println("A student with this ID already exists, try another.");
            return;
        }
        System.out.print("Enter name : ");
        String name = sc.nextLine();
        System.out.print("Enter password : ");
        String password = sc.nextLine();
        System.out.print("Enter program : ");
        String program = sc.nextLine();
        int batch = readInt("Enter batch : ");
        double cgpa = readDouble("Enter CGPA : ");

        Student student;
        try {
            student = new Student(id, name, program,
                    Passwords.hash(password), batch, cgpa, false);
            // Validate the plain password rules before accepting the record.
            Student check = new Student(id, name, program, password, batch, cgpa, false);
            String error = check.validationError();
            if (error != null) {
                System.out.println("Not saved: " + error);
                return;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Not saved: " + e.getMessage());
            return;
        }
        if (append(STUDENT_FILE, student.toFileString())) {
            System.out.println("Student added successfully.");
        }
    }

    void viewStudentById() {
        int id = readInt("Enter the ID : ");
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("Not found!");
        } else {
            student.displayInfo();
        }
    }

    void listAllStudents() {
        List<Student> students = readStudents();
        if (students.isEmpty()) {
            System.out.println("No students yet. Add one from the menu.");
            return;
        }
        System.out.println("=========== All Students ===========");
        System.out.printf("%-8s %-24s %-10s %-8s %s%n",
                "ID", "Name", "Program", "Batch", "CGPA");
        double total = 0;
        for (Student s : students) {
            System.out.printf("%-8d %-24s %-10s %-8d %.2f%n",
                    s.getId(), s.getName(), s.getProgram(), s.getBatch(), s.getCgpa());
            total += s.getCgpa();
        }
        System.out.printf("Total: %d student(s), average CGPA %.2f%n",
                students.size(), total / students.size());
    }

    void assignCourse() {
        int id = readInt("Enter Student ID : ");
        if (id <= 0 || findStudent(id) == null) {
            System.out.println("No student with that ID — add the student first.");
            return;
        }
        System.out.print("Enter Course Name : ");
        String name = sc.nextLine();
        Course course;
        try {
            course = new Course(id, name);
        } catch (IllegalArgumentException e) {
            System.out.println("Not saved: " + e.getMessage());
            return;
        }
        for (String existing : coursesOf(id)) {
            if (existing.equalsIgnoreCase(course.getCourse())) {
                System.out.println("That course is already assigned to this student.");
                return;
            }
        }
        if (append(COURSE_FILE, course.toFileString())) {
            System.out.println("Course assigned successfully.");
        }
    }

    void viewCourseById() {
        int id = readInt("Enter the student ID to view courses : ");
        List<String> courses = coursesOf(id);
        if (courses.isEmpty()) {
            System.out.println("This student has no courses assigned.");
            return;
        }
        System.out.println("Courses for student " + id + ":");
        for (String course : courses) {
            System.out.println("  - " + course);
        }
    }

    // ---- file helpers ---------------------------------------------------

    private Student findStudent(int id) {
        for (Student student : readStudents()) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private List<Student> readStudents() {
        List<Student> students = new ArrayList<>();
        try (RandomAccessFile raf = new RandomAccessFile(STUDENT_FILE, "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                Student student = parseStudent(line);
                if (student != null) {
                    students.add(student);
                }
            }
        } catch (IOException e) {
            // Missing file simply means no students yet.
        }
        return students;
    }

    private static Student parseStudent(String line) {
        line = line.trim();
        if (line.isEmpty() || line.startsWith("#")) {
            return null;
        }
        String[] parts = line.split(",", -1);
        if (parts.length < 6) {
            return null;
        }
        try {
            return new Student(
                    Integer.parseInt(parts[0].trim()), parts[1], parts[2], parts[3],
                    Integer.parseInt(parts[4].trim()),
                    Double.parseDouble(parts[5].trim()), false);
        } catch (NumberFormatException e) {
            return null; // skip malformed rows instead of crashing
        }
    }

    private List<String> coursesOf(int id) {
        List<String> courses = new ArrayList<>();
        try (RandomAccessFile raf = new RandomAccessFile(COURSE_FILE, "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split(",", 2);
                if (parts.length < 2) {
                    continue;
                }
                try {
                    if (Integer.parseInt(parts[0].trim()) == id) {
                        courses.add(parts[1].trim());
                    }
                } catch (NumberFormatException ignored) {
                    // skip malformed rows
                }
            }
        } catch (IOException e) {
            // Missing file simply means no courses yet.
        }
        return courses;
    }

    private boolean append(String file, String record) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(record);
            return true;
        } catch (IOException e) {
            System.out.println("Could not save to " + file + ": " + e.getMessage());
            return false;
        }
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(sc.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
