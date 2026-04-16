public class Course {
    private int courseId;
    private String courseName;
    private double fee;

    // Constructor
    public Course(int courseId, String courseName, double fee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.fee = fee;
    }

    // Getter
    public int getCourseId() {
        return courseId;
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId +
               ", Course Name: " + courseName +
               ", Fee: " + fee;
    }
}
