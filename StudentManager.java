import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of student records and provides operations for CRUD tasks.
 */
public class StudentManager {
    private final ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    /**
     * Adds a new student if the student ID does not already exist.
     *
     * @param student the student to add
     * @return true if the student was added successfully, false if duplicate ID exists
     */
    public boolean addStudent(Student student) {
        if (student == null || studentExists(student.getStudentId())) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Returns a list of all students.
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Finds a student by ID.
     *
     * @param studentId the ID to search
     * @return the student if found, or null if no match exists
     */
    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }
        return null;
    }

    /**
     * Updates the student details for an existing student.
     *
     * @param studentId the ID of the student to update
     * @param updatedStudent the updated student data
     * @return true if update succeeded, false if student not found or IDs conflict
     */
    public boolean updateStudent(String studentId, Student updatedStudent) {
        Student existingStudent = findStudentById(studentId);
        if (existingStudent == null) {
            return false;
        }
        if (!studentId.equalsIgnoreCase(updatedStudent.getStudentId()) && studentExists(updatedStudent.getStudentId())) {
            return false;
        }

        existingStudent.setStudentId(updatedStudent.getStudentId());
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setEmail(updatedStudent.getEmail());
        return true;
    }

    /**
     * Deletes a student by their ID.
     *
     * @param studentId the ID of the student to delete
     * @return true if deletion succeeded, false if not found
     */
    public boolean deleteStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        return students.remove(student);
    }

    /**
     * Checks if a student ID already exists in the system.
     */
    public boolean studentExists(String studentId) {
        return findStudentById(studentId) != null;
    }
}
