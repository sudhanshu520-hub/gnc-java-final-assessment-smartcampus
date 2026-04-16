import java.util.*;
import java.io.*;

public class SmartCampusSystem {

    static HashMap<Integer, Student> students = new HashMap<>();
    static HashMap<Integer, Course> courses = new HashMap<>();
    static HashMap<Integer, ArrayList<Integer>> enrollments = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== SMART CAMPUS MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. View Students");
            System.out.println("5. View Enrollments");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent(sc);
                        break;

                    case 2:
                        addCourse(sc);
                        break;

                    case 3:
                        enrollStudent(sc);
                        break;

                    case 4:
                        viewStudents();
                        break;

                    case 5:
                        viewEnrollments();
                        break;

                    case 6:
                        saveDataToFile();
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        throw new InvalidInputException("Invalid menu choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter valid numeric input.");
                sc.nextLine();

            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void addStudent(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        students.put(id, new Student(id, name, email));
        System.out.println("Student added successfully.");
    }

    static void addCourse(Scanner sc) {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Fee: ");
        double fee = sc.nextDouble();

        courses.put(id, new Course(id, name, fee));
        System.out.println("Course added successfully.");
    }

    static void enrollStudent(Scanner sc) throws InvalidInputException {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        if (!students.containsKey(studentId)) {
            throw new InvalidInputException("Student not found.");
        }

        if (!courses.containsKey(courseId)) {
            throw new InvalidInputException("Course not found.");
        }

        enrollments.putIfAbsent(studentId, new ArrayList<>());
        enrollments.get(studentId).add(courseId);

        EnrollmentThread thread =
                new EnrollmentThread(studentId, courseId);
        thread.start();
    }

    static void viewStudents() {
        for (Student student : students.values()) {
            System.out.println(student);
        }
    }

    static void viewEnrollments() {
        for (Integer studentId : enrollments.keySet()) {
            System.out.println("Student ID: " + studentId +
                    " enrolled in courses: " +
                    enrollments.get(studentId));
        }
    }

    static void saveDataToFile() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student student : students.values()) {
                writer.write(student.toString() + "\n");
            }

            writer.close();
            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
