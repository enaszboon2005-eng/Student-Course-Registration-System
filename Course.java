public class Course {
    private final String code;
    private final String title;
    private final int capacity;
    private int enrolledStudents;

    public Course(String code, String title, int capacity) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.enrolledStudents = 0;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean hasAvailableSeats() {
        return enrolledStudents < capacity;
    }

    public boolean enrollStudent() {
        if (!hasAvailableSeats()) {
            return false;
        }
        enrolledStudents++;
        return true;
    }

    @Override
    public String toString() {
        return code + " - " + title + " (Seats: "
                + (capacity - enrolledStudents) + "/" + capacity + ")";
    }
}
