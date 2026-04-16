public class Student {
    private int studentId;
    private String name;
    private String email;

    // Constructor
    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    // Getter
    public int getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
               ", Name: " + name +
               ", Email: " + email;
    }
}
