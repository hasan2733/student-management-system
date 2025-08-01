import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;


public class AdmissionOfficer {
    private String username;
    private String password;

    AdmissionOfficer(String username,String password)
    {
        if(username.length()>=4) {
            this.username = username;
        }
        else
        {
            this.username = null;
        }
        if(password.length()>=8) {
            this.password = password;
        }
        else
        {
            this.password = null;
        }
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

            try {
                if (username.length() >= 4 && password.length() >= 8) {
                    raf.seek(raf.length());
                    raf.writeBytes(username + "," + password + "\n");
                    raf.close();
                    System.out.println("Successfully registered");
                    return true;
                }
                else
                {
                    System.out.println("username must 4 character and password must 8 character");
                    return false;
                }
            }
            catch (NullPointerException e)
            {
                System.out.println("username must 4 character and password must 8 character");
            }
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
