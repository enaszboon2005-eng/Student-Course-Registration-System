import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final RegistrationSystem system = new RegistrationSystem();

    public static void main(String[] args) {
        addSampleData();

        int choice;
        do {
            showMenu();
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addCourse();
                    break;
                case 3:
                    displayAvailableCourses();
                    break;
                case 4:
                    registerStudent();
                    break;
                case 5:
                    displayStudentCourses();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void addSampleData() {
        system.addStudent(new Student("S1001", "Ahmad Ali"));
        system.addStudent(new Student("S1002", "Sara Omar"));
        system.addCourse(new Course("CS101", "Introduction to Programming", 2));
        system.addCourse(new Course("IT202", "Database Systems", 3));
    }

    private static void showMenu() {
        System.out.println("\n=== Student Course Registration System ===");
        System.out.println("1. Add a student");
        System.out.println("2. Add a course");
        System.out.println("3. Display available courses");
        System.out.println("4. Register a student in a course");
        System.out.println("5. Display a student's registered courses");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and name cannot be empty.");
            return;
        }

        boolean added = system.addStudent(new Student(id, name));
        System.out.println(added ? "Student added successfully."
                                 : "A student with this ID already exists.");
    }

    private static void addCourse() {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine().trim();
        System.out.print("Enter course title: ");
        String title = scanner.nextLine().trim();
        int capacity = readInt("Enter course capacity: ");

        if (code.isEmpty() || title.isEmpty() || capacity <= 0) {
            System.out.println("Please enter valid course details.");
            return;
        }

        boolean added = system.addCourse(new Course(code, title, capacity));
        System.out.println(added ? "Course added successfully."
                                 : "A course with this code already exists.");
    }

    private static void displayAvailableCourses() {
        List<Course> available = system.getAvailableCourses();
        System.out.println("\nAvailable Courses:");
        if (available.isEmpty()) {
            System.out.println("No available courses.");
            return;
        }
        for (Course course : available) {
            System.out.println(course);
        }
    }

    private static void registerStudent() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine().trim();
        System.out.print("Enter course code: ");
        String courseCode = scanner.nextLine().trim();

        boolean registered = system.registerStudentInCourse(studentId, courseCode);
        System.out.println(registered ? "Registration completed successfully."
                : "Registration failed. Check the student, course, seats, or duplicate registration.");
    }

    private static void displayStudentCourses() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine().trim();
        Student student = system.findStudent(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\nCourses registered by " + student.getName() + ":");
        if (student.getRegisteredCourses().isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }
        for (Course course : student.getRegisteredCourses()) {
            System.out.println(course.getCode() + " - " + course.getTitle());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
