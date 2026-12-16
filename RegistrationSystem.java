import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {
    private final List<Student> students = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    public boolean addStudent(Student student) {
        for (Student existing : students) {
            if (existing.getId().equalsIgnoreCase(student.getId())) {
                return false;
            }
        }
        students.add(student);
        return true;
    }

    public boolean addCourse(Course course) {
        for (Course existing : courses) {
            if (existing.getCode().equalsIgnoreCase(course.getCode())) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    public List<Course> getAvailableCourses() {
        List<Course> available = new ArrayList<>();
        for (Course course : courses) {
            if (course.hasAvailableSeats()) {
                available.add(course);
            }
        }
        return available;
    }

    public Student findStudent(String studentId) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }

    public Course findCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equalsIgnoreCase(courseCode)) {
                return course;
            }
        }
        return null;
    }

    public boolean registerStudentInCourse(String studentId, String courseCode) {
        Student student = findStudent(studentId);
        Course course = findCourse(courseCode);

        if (student == null || course == null || !course.hasAvailableSeats()) {
            return false;
        }

        if (!student.registerCourse(course)) {
            return false;
        }

        if (!course.enrollStudent()) {
            student.getRegisteredCourses().remove(course);
            return false;
        }
        return true;
    }

    public List<Student> getStudents() {
        return students;
    }
}
