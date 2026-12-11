import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * An admission officer account, persisted in {@code officer.txt} as
 * {@code username,storedPassword} where the password is a PBKDF2 hash
 * (see {@link Passwords}).
 */
public class AdmissionOfficer {
    static final String FILE = "officer.txt";

    private final String username;
    private final String password;

    AdmissionOfficer(String username, String password) {
        this.username = username == null ? "" : username.trim();
        this.password = password == null ? "" : password;
    }

    static boolean isValidUsername(String username) {
        return username != null && username.trim().length() >= 4
                && !username.contains(",") && !username.contains("\n");
    }

    static boolean isValidPassword(String password) {
        return password != null && password.length() >= 8
                && !password.contains(",") && !password.contains("\n");
    }

    boolean validLogin() {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] parts = parseLine(line);
                if (parts != null && parts[0].equalsIgnoreCase(username)
                        && Passwords.verify(password, parts[1])) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + FILE + " — register first.");
        }
        return false;
    }

    boolean registerOfficer() {
        if (!isValidUsername(username)) {
            System.out.println("Username must be at least 4 characters (no commas).");
            return false;
        }
        if (!isValidPassword(password)) {
            System.out.println("Password must be at least 8 characters (no commas).");
            return false;
        }
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] parts = parseLine(line);
                if (parts != null && parts[0].equalsIgnoreCase(username)) {
                    System.out.println("That username already exists, please try another.");
                    return false;
                }
            }
            raf.seek(raf.length());
            raf.writeBytes(username + "," + Passwords.hash(password) + "\n");
            System.out.println("Successfully registered. You can log in now.");
            return true;
        } catch (IOException e) {
            System.out.println("Could not save to " + FILE + ": " + e.getMessage());
            return false;
        }
    }

    /** Returns {username, storedPassword}, or null for blank/comment/bad lines. */
    private static String[] parseLine(String line) {
        line = line.trim();
        if (line.isEmpty() || line.startsWith("#")) {
            return null;
        }
        String[] parts = line.split(",", 2);
        return parts.length == 2 ? parts : null;
    }
}
