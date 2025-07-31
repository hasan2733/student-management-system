import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;


public class AdmissionOfficer {
    private String username;
    private String password;

    AdmissionOfficer(String username,String password)
    {
        this.username = username;
        this.password = password;
    }

    boolean validLogin()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("officer.txt","r");
            String line;
            while ((line = raf.readLine())!= null)
            {
                String[] parts = line.split(",");
                if(parts[0].equals(username) && parts[1].equals(password))
                {
                    raf.close();
                    return true;
                }
            }
            raf.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not Found");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            System.out.println("Failed to load");
            e.printStackTrace();
        }
        return false;
    }

    boolean registerOfficer()
    {
        try{
            RandomAccessFile raf = new RandomAccessFile("officer.txt","rw");
            String line;
            while ((line = raf.readLine()) != null)
            {
                String[] parts = line.split(",");
                if(parts[0].equals(username))
                {
                    System.out.println("The user name already exit, please try others...");
                    raf.close();
                    return false;
                }
            }

            raf.seek(raf.length());
            raf.writeBytes(username + "," + password + "\n");
            raf.close();
            System.out.println("Successfully registered");
            return true;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File Not Found");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            System.out.println("Failed to laed");
            e.printStackTrace();
        }
        return false;
    }
}
