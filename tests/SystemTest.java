/** Tiny assertion harness — no test framework needed. Run: java -cp out SystemTest */
public class SystemTest {
    public static void main(String[] args) {
        // Password hashing: round-trip, wrong password, legacy plain text.
        String stored = Passwords.hash("correct horse");
        check(stored.startsWith("pbkdf2$"), "hash format");
        check(Passwords.verify("correct horse", stored), "verify correct");
        check(!Passwords.verify("wrong horse", stored), "reject wrong");
        check(Passwords.verify("legacy123", "legacy123"), "legacy plain accepted");
        check(!Passwords.verify("legacy124", "legacy123"), "legacy wrong rejected");

        // Officer credential rules.
        check(AdmissionOfficer.isValidUsername("officer1"), "username ok");
        check(!AdmissionOfficer.isValidUsername("ab"), "username too short");
        check(!AdmissionOfficer.isValidUsername("bad,name"), "username comma");
        check(AdmissionOfficer.isValidPassword("12345678"), "password ok");
        check(!AdmissionOfficer.isValidPassword("short"), "password too short");

        // Student validation.
        check(new Student(1, "Abid Hasan", "CSE", "password1", 65, 4.0, false)
                .isValid(), "student valid");
        check(!new Student(0, "Abid Hasan", "CSE", "password1", 65, 4.0, false)
                .isValid(), "id must be positive");
        check(!new Student(1, "Abid123", "CSE", "password1", 65, 4.0, false)
                .isValid(), "name with digits invalid");
        check(!new Student(1, "Abid Hasan", "CSE", "password1", 65, 4.5, false)
                .isValid(), "cgpa above 4 invalid");
        check(new Student(1, "Abid Hasan", "CSE", "password1", 65, 0.0, false)
                .isValid(), "cgpa 0 allowed");

        // Course validation.
        check("1,CSE281\n".equals(new Course(1, " CSE281 ").toFileString()),
                "course record trimmed");
        boolean threw = false;
        try {
            new Course(1, "CSE,281");
        } catch (IllegalArgumentException e) {
            threw = true;
        }
        check(threw, "course comma rejected");

        System.out.println("All tests passed.");
    }

    private static void check(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError("FAILED: " + label);
        }
    }
}
