import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        int id = readInt("Student ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        String name = readText("Student name: ");
        int age = readInt("Age: ");
        if (age < 1 || age > 100) {
            System.out.println("Enter an age between 1 and 100.");
            return;
        }
        String course = readText("Course: ");

        Student student = new Student(id, name, age, course);
        if (manager.addStudent(student)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with this ID already exists.");
        }
    }

    private static void viewStudents() {
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student student = manager.findStudent(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        if (manager.findStudent(id) == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readText("New name: ");
        int age = readInt("New age: ");
        if (age < 1 || age > 100) {
            System.out.println("Enter an age between 1 and 100.");
            return;
        }
        String course = readText("New course: ");

        if (manager.updateStudent(id, name, age, course)) {
            System.out.println("Student updated successfully.");
        }
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        if (manager.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
