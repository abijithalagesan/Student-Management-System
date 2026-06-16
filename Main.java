import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Entry point for the Student Management System application.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager studentManager = new StudentManager();
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    public static void main(String[] args) {
        printHeader();
        boolean keepRunning = true;

        while (keepRunning) {
            printMenu();
            int choice = readMenuChoice();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudentById();
                case 4 -> updateStudentDetails();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("\nExiting the application. Thank you for using the Student Management System.");
                    keepRunning = false;
                }
                default -> System.out.println("Invalid selection. Please select a number between 1 and 6.");
            }
        }
        scanner.close();
    }

    private static void printHeader() {
        System.out.println("===============================================================");
        System.out.println("                    STUDENT MANAGEMENT SYSTEM                  ");
        System.out.println("===============================================================");
        System.out.println("Author: Abijith A | Intern ID: CITS4993");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit Application");
        System.out.print("Select an option [1-6]: ");
    }

    private static int readMenuChoice() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String studentId = readStudentId(true);
        if (studentId == null) {
            return;
        }

        String name = readNonEmptyString("Name");
        String department = readNonEmptyString("Department");
        String email = readValidEmail();

        Student student = new Student(studentId, name, department, email);
        boolean added = studentManager.addStudent(student);
        if (added) {
            System.out.println("Success: Student added successfully.");
        } else {
            System.out.println("Error: Student ID already exists. Cannot add duplicate records.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Registered Students ---");
        List<Student> students = studentManager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students are currently registered.");
            return;
        }
        printStudentTableHeader();
        for (Student student : students) {
            System.out.println(student.toTableRow());
        }
        printStudentTableFooter();
    }

    private static void searchStudentById() {
        System.out.println("\n--- Search Student by ID ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        if (studentId.isEmpty()) {
            System.out.println("Error: Student ID cannot be empty.");
            return;
        }
        Student student = studentManager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found for ID: " + studentId);
        } else {
            printStudentTableHeader();
            System.out.println(student.toTableRow());
            printStudentTableFooter();
        }
    }

    private static void updateStudentDetails() {
        System.out.println("\n--- Update Student Details ---");
        System.out.print("Enter Student ID to update: ");
        String existingId = scanner.nextLine().trim();
        if (existingId.isEmpty()) {
            System.out.println("Error: Student ID cannot be empty.");
            return;
        }
        Student existingStudent = studentManager.findStudentById(existingId);
        if (existingStudent == null) {
            System.out.println("Error: No student found with ID " + existingId);
            return;
        }

        System.out.println("Leave entry blank to keep the current value.");
        System.out.print("New Student ID [" + existingStudent.getStudentId() + "]: ");
        String studentId = scanner.nextLine().trim();
        if (studentId.isEmpty()) {
            studentId = existingStudent.getStudentId();
        } else if (!studentId.equalsIgnoreCase(existingStudent.getStudentId()) && studentManager.studentExists(studentId)) {
            System.out.println("Error: New Student ID already exists. Update cancelled.");
            return;
        }

        System.out.print("New Name [" + existingStudent.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = existingStudent.getName();
        }

        System.out.print("New Department [" + existingStudent.getDepartment() + "]: ");
        String department = scanner.nextLine().trim();
        if (department.isEmpty()) {
            department = existingStudent.getDepartment();
        }

        System.out.print("New Email [" + existingStudent.getEmail() + "]: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            email = existingStudent.getEmail();
        } else if (!EMAIL_PATTERN.matcher(email).matches()) {
            System.out.println("Error: Invalid email format. Update cancelled.");
            return;
        }

        Student updatedStudent = new Student(studentId, name, department, email);
        boolean updated = studentManager.updateStudent(existingId, updatedStudent);
        if (updated) {
            System.out.println("Success: Student details updated.");
        } else {
            System.out.println("Error: Unable to update student. Please try again.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter Student ID to delete: ");
        String studentId = scanner.nextLine().trim();
        if (studentId.isEmpty()) {
            System.out.println("Error: Student ID cannot be empty.");
            return;
        }

        boolean deleted = studentManager.deleteStudent(studentId);
        if (deleted) {
            System.out.println("Success: Student removed from the system.");
        } else {
            System.out.println("Error: No student found with ID " + studentId);
        }
    }

    private static String readStudentId(boolean checkDuplicate) {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        if (studentId.isEmpty()) {
            System.out.println("Error: Student ID cannot be empty.");
            return null;
        }
        if (checkDuplicate && studentManager.studentExists(studentId)) {
            System.out.println("Error: Student ID already exists.");
            return null;
        }
        return studentId;
    }

    private static String readNonEmptyString(String fieldName) {
        System.out.print("Enter " + fieldName + ": ");
        String value = scanner.nextLine().trim();
        while (value.isEmpty()) {
            System.out.println("Error: " + fieldName + " cannot be empty.");
            System.out.print("Enter " + fieldName + ": ");
            value = scanner.nextLine().trim();
        }
        return value;
    }

    private static String readValidEmail() {
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        while (!EMAIL_PATTERN.matcher(email).matches()) {
            System.out.println("Error: Please enter a valid email address.");
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
        }
        return email;
    }

    private static void printStudentTableHeader() {
        System.out.println("+------------+----------------------+-----------------+---------------------------+");
        System.out.println("| Student ID | Name                 | Department      | Email                     |");
        System.out.println("+------------+----------------------+-----------------+---------------------------+");
    }

    private static void printStudentTableFooter() {
        System.out.println("+------------+----------------------+-----------------+---------------------------+");
    }
}
