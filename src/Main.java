import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean authenticated = false;
        boolean exit = false;

        while (!authenticated && !exit)
        {
            System.out.println("=====Officer Portal=====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print ("Choose an option : ");
            int opt;
            try {
                opt = sc.nextInt();
                sc.nextLine();
            }
            catch (Exception e)
            {
                sc.nextLine();
                opt = 6;
            }
            switch (opt){
                case 1:
                    System.out.print("Enter new username :");
                    String name = sc.nextLine();

                    System.out.print("Enter new password :");
                    String pass = sc.nextLine();

                    AdmissionOfficer admissionOfficer = new AdmissionOfficer(name,pass);
                    try {
                        admissionOfficer.registerOfficer();
                    }
                    catch (Exception e)
                    {
                        System.out.println("Error Try Again...");
                    }
                    break;
                case 2:
                    System.out.print("Enter  username :");
                    String name1 = sc.nextLine();

                    System.out.print("Enter  password :");
                    String pass1 = sc.nextLine();

                    AdmissionOfficer officer = new AdmissionOfficer(name1,pass1);
                    if(officer.validLogin())
                    {
                        System.out.println("Login Successfully");
                        authenticated = true;
                    }
                    else
                    {
                        System.out.println("Unsuccessful Try later......");
                    }
                    break;
                case 3:
                    System.out.println("Good Bye...");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid opinion");
            }
        }

        if(authenticated)
        {
            StudentManagementSystem sms = new StudentManagementSystem();
            boolean f = true;
            while (f)
            {
                System.out.println("=====Welcome to Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Student By ID");
                System.out.println("3. Assign Course");
                System.out.println("4. View Courses By ID");
                System.out.println("5. Exit");

                System.out.print("Choose an option : ");
                int opt;
                try {
                    opt = sc.nextInt();
                    sc.nextLine();
                }
                catch (Exception e)
                {
                    sc.nextLine();
                    opt=11;
                }

                switch (opt){
                    case 1:
                        sms.addStudent();
                        break;
                    case 2:
                        sms.veiwStudentById();
                        break;
                    case 3:
                        sms.assignCourse();
                        break;
                    case 4:
                        sms.veiwCourseById();
                        break;
                    case 5:
                        System.out.println("Logging out...");
                        f=false;
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            }
        }
    }
}