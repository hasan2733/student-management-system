import java.util.Scanner;

/**
 * Student Management System — console app for admission officers.
 * Register/login first, then manage student records and course assignments.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!officerPortal(sc)) {
            return;
        }
        StudentManagementSystem sms = new StudentManagementSystem();
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("===== Student Management System =====");
            System.out.println("  1. Add Student");
            System.out.println("  2. View Student by ID");
            System.out.println("  3. Assign Course");
            System.out.println("  4. View Courses by ID");
            System.out.println("  5. List All Students");
            System.out.println("  6. Exit");
            switch (readOption(sc)) {
                case 1 -> sms.addStudent();
                case 2 -> sms.viewStudentById();
                case 3 -> sms.assignCourse();
                case 4 -> sms.viewCourseById();
                case 5 -> sms.listAllStudents();
                case 6 -> {
                    System.out.println("Logging out... Good bye!");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    /** Returns true once an officer is logged in. */
    private static boolean officerPortal(Scanner sc) {
        while (true) {
            System.out.println();
            System.out.println("===== Officer Portal =====");
            System.out.println("  1. Register");
            System.out.println("  2. Login");
            System.out.println("  3. Exit");
            switch (readOption(sc)) {
                case 1 -> {
                    System.out.print("Enter new username : ");
                    String name = sc.nextLine();
                    System.out.print("Enter new password : ");
                    String pass = sc.nextLine();
                    new AdmissionOfficer(name, pass).registerOfficer();
                }
                case 2 -> {
                    System.out.print("Enter username : ");
                    String name = sc.nextLine();
                    System.out.print("Enter password : ");
                    String pass = sc.nextLine();
                    if (new AdmissionOfficer(name, pass).validLogin()) {
                        System.out.println("Login successful. Welcome, " + name.trim() + "!");
                        return true;
                    }
                    System.out.println("Login unsuccessful. Check your credentials.");
                }
                case 3 -> {
                    System.out.println("Good bye!");
                    return false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static int readOption(Scanner sc) {
        System.out.print("Choose an option : ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
