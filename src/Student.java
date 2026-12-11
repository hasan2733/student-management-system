/**
 * A student record, persisted in {@code student.txt} as
 * {@code id,name,program,storedPassword,batch,cgpa}.
 */
public class Student {
    private final int id;
    private final String name;
    private final String program;
    private final String password;
    private final int batch;
    private final double cgpa;

    Student(int id, String name, String program, String password,
            int batch, double cgpa, boolean validate) {
        this.id = id;
        this.name = name == null ? "" : name.trim();
        this.program = program == null ? "" : program.trim();
        this.password = password == null ? "" : password;
        this.batch = batch;
        this.cgpa = cgpa;
        if (validate && !isValid()) {
            throw new IllegalArgumentException(validationError());
        }
    }

    boolean isValid() {
        return validationError() == null;
    }

    /** First validation problem found, or null when the record is valid. */
    String validationError() {
        if (id <= 0) {
            return "Student ID must be a positive number.";
        }
        if (!isValidName(name)) {
            return "Name must be at least 3 letters (letters, spaces, . and ' only).";
        }
        if (program.isEmpty() || program.contains(",")) {
            return "Program is required (no commas).";
        }
        if (!AdmissionOfficer.isValidPassword(password)) {
            return "Password must be at least 8 characters (no commas).";
        }
        if (batch <= 0) {
            return "Batch must be a positive number.";
        }
        if (cgpa < 0.0 || cgpa > 4.0) {
            return "CGPA must be between 0.00 and 4.00.";
        }
        return null;
    }

    static boolean isValidName(String name) {
        if (name == null || name.trim().length() < 3) {
            return false;
        }
        for (char c : name.trim().toCharArray()) {
            if (!Character.isLetter(c) && c != ' ' && c != '.' && c != '\'') {
                return false;
            }
        }
        return true;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getProgram() {
        return program;
    }

    int getBatch() {
        return batch;
    }

    double getCgpa() {
        return cgpa;
    }

    String toFileString() {
        return id + "," + name + "," + program + "," + password
                + "," + batch + "," + cgpa + "\n";
    }

    void displayInfo() {
        System.out.println("========= Student Information =========");
        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Program : " + program);
        System.out.println("Batch   : " + batch);
        System.out.printf("CGPA    : %.2f%n", cgpa);
    }
}
