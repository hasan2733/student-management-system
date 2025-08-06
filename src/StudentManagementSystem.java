import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class StudentManagementSystem {

    Scanner sc = new Scanner(System.in);

    void addStudent()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("student.txt","rw");
            raf.seek(raf.length());

            System.out.print("Enter Student ID : ");
            int id;
            try {
                id = sc.nextInt();
                sc.nextLine();
            }
            catch (Exception e)
            {
                sc.nextLine();
                id = 0;
            }

            if(id == 0)
            {
                System.out.println("Invalid ID");
                raf.close();
                return;
            }
            boolean exits = false;
            try {
                RandomAccessFile raf1 = new RandomAccessFile("student.txt", "r");
                String line;
                while ((line = raf1.readLine()) != null)
                {
                    line = line.trim();
                    if(line.isEmpty())
                        continue;
                    String[] parts = line.split(",");

                    int exId = Integer.parseInt(parts[0]);
                    if(exId == id )
                    {
                        exits = true;
                        break;
                    }

                }
                if(exits)
                {
                    System.out.println("A student with this id already exists,try other..");
                    raf1.close();
                    return;
                }
                raf1.close();
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            System.out.print("Enter name : ");
            String name = sc.nextLine();

            System.out.print("Enter password : ");
            String password = sc.nextLine();

            System.out.print("Enter program : ");
            String program = sc.nextLine();

            System.out.print("Enter batch : ");
            int batch;
            try {
                batch=sc.nextInt();
                sc.nextLine();
            }
            catch (Exception e)
            {
                sc.nextLine();
                batch = 0;
            }

            System.out.print("Enter cgpa : ");
            double cgpa;
            try{
                cgpa = sc.nextDouble();
            }
            catch (Exception e)
            {
                sc.nextLine();
                cgpa = 0.0;
            }

            Student st  = new Student(id,name,program,password,batch,cgpa,true);
            raf.writeBytes(st.toFIleString());
            raf.close();
            System.out.println("Student added successfully");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            System.out.println("Failed to load");
            e.printStackTrace();
        }
    }

    void veiwStudentById()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("student.txt","r");
            System.out.print("Enter the ID : ");
            int id = sc.nextInt();
            boolean f = false;
            String line;
            while ((line = raf.readLine()) != null)
            {
                line = line.trim();
                if(line.isEmpty())
                    continue;
                String[] parts = line.split(",");
                int std = Integer.parseInt(parts[0]);
                if(parts.length<6)
                    continue;
                if(std == id)
                {
                    Student st = new Student(std,parts[1],parts[2],parts[3],Integer.parseInt(parts[4]),Double.parseDouble(parts[5]),false);
                    st.displayInto();
                    f = true;
                    break;
                }
            }
            if(!f)
            {
                System.out.println("Not Found!");
            }
            raf.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File Not Found");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            System.out.println("Failed to load");
            e.printStackTrace();
        }
    }

    void assignCourse()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("course.txt","rw");
            raf.seek(raf.length());

            System.out.print("Enter Student Id : ");

            int id;
            while(true) {
                try {
                    id = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (Exception e) {
                    System.out.println("Enter valid Input");
                    sc.nextLine();
                }
            }

            System.out.print("Enter Course Name : ");
            String cname = sc.nextLine();

            Course course = new Course(id,cname);
            raf.writeBytes(course.toFileString(id,cname));
            raf.close();
            System.out.println("Course assign successfully");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found");
            e.printStackTrace();
        }
        catch (IOException  e)
        {
            System.out.println("Failed to load");
        }
    }

    void veiwCourseById()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("course.txt","r");
            System.out.println("Enter the student id to view course");
            int id;
            while (true){
                try {
                     id = sc.nextInt();
                     sc.nextLine();
                     break;
                }
                catch (Exception e)
                {
                    System.out.println("Enter valid id");
                    sc.nextLine();
                }
            }

            String line;
            boolean f = false;
            while ((line = raf.readLine()) != null)
            {
                String[] parts = line.split(",");
                if(parts.length<2)
                    continue;
                String idPart = parts[0].trim();
                if(idPart.isEmpty())
                    continue;

                int sid;
                try {
                    sid = Integer.parseInt(parts[0]);
                }
                catch (NumberFormatException e)
                {
                    continue;
                }
                if(sid == id)
                {
                    System.out.println("Course " + parts[1]);
                    f=true;
                }
            }
            if(!f)
            {
                System.out.println("This student don't have any course");
            }
            raf.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File Not Found");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            System.out.println("Failed to load");
            e.printStackTrace();
        }
    }
}
