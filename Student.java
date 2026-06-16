import java.util.Objects;

/**
 * Represents a student record in the Student Management System.
 */
public class Student {
    private String studentId;
    private String name;
    private String department;
    private String email;

    /**
     * Constructs a new Student with the provided details.
     *
     * @param studentId the student ID
     * @param name the student name
     * @param department the student department
     * @param email the student email address
     */
    public Student(String studentId, String name, String department, String email) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a formatted row for display in the console table.
     */
    public String toTableRow() {
        return String.format("| %-10s | %-20s | %-15s | %-25s |", 
                studentId, name, department, email);
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
