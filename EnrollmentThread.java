public class EnrollmentThread extends Thread {
    private int studentId;
    private int courseId;

    public EnrollmentThread(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    @Override
    public void run() {
        try {
            System.out.println("Processing enrollment...");
            Thread.sleep(2000);

            System.out.println("Enrollment completed for Student ID "
                    + studentId + " in Course ID " + courseId);

        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }
    }
}
