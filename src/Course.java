/**
 * A course assignment, persisted in {@code course.txt} as
 * {@code studentId,courseName}.
 */
public class Course {
    private final int id;
    private final String course;

    Course(int id, String course) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (course == null || course.trim().isEmpty() || course.contains(",")) {
            throw new IllegalArgumentException("Course name is required (no commas).");
        }
        this.id = id;
        this.course = course.trim();
    }

    int getId() {
        return id;
    }

    String getCourse() {
        return course;
    }

    String toFileString() {
        return id + "," + course + "\n";
    }
}
