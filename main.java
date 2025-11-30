
import java.util.InputMismatchException;
import java.util.Scanner;

// ================= CUSTOM EXCEPTION =================
class InvalidMarksException extends Exception {

    public InvalidMarksException(String message) {
        super(message);
    }
}

// ================= STUDENT CLASS =================
class Student {

    private int rollNumber;
    private String studentName;
    private int[] marks;

    public Student(int rollNumber, String studentName, int[] marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
    }

    public void validateMarks() throws InvalidMarksException {
        if (marks == null) {
            throw new InvalidMarksException("Marks data missing for roll number " + rollNumber);
        }

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 0 || marks[i] > 100) {
                throw new InvalidMarksException(
                        "Invalid marks for subject " + (i + 1) + ": " + marks[i]
                );
            }
        }
    }

    public double calculateAverage() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return (double) sum / marks.length;
    }

    public String getResultStatus() {
        double avg = calculateAverage();

        for (int m : marks) {
            if (m < 35) {
                return "Fail";
            }
        }
        return avg >= 35 ? "Pass" : "Fail";
    }

    public void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.print("Marks: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
        System.out.println("Average: " + calculateAverage());
        System.out.println("Result: " + getResultStatus());
    }

    public int getRollNumber() {
        return rollNumber;
    }
}

// ================= RESULT MANAGER (MAIN CLASS) =================
public class ResultManager {

    private Student[] students;
    private int count;
    private Scanner scanner;

    public ResultManager(int capacity) {
        students = new Student[capacity];
        count = 0;
        scanner = new Scanner(System.in);
    }

    public void addStudent() throws InvalidMarksException {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name cannot be empty.");
            }

            int[] marks = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();
            }

            Student s = new Student(roll, name.trim(), marks);
            s.validateMarks();

            if (count < students.length) {
                students[count++] = s;
                System.out.println("Student added successfully.\n");
            } else {
                System.out.println("Student list full. Cannot add more.");
            }

        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Invalid input format. Please enter numbers only.");
        }
    }

    public void showStudentDetails() {
        try {
            System.out.print("Enter Roll Number to search: ");
            int roll = scanner.nextInt();

            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (students[i].getRollNumber() == roll) {
                    students[i].displayResult();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student not found.");
            }

        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Roll number must be an integer.");
        }
    }

    public void mainMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== Student Result Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Student Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        try {
                            addStudent();
                        } catch (InvalidMarksException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 2:
                        showStudentDetails();
                        break;

                    case 3:
                        System.out.println("Exiting program. Thank you!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Enter 1–3.");
                }

            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        ResultManager manager = new ResultManager(100);

        try {
            manager.mainMenu();
        } finally {
            manager.scanner.close();
            System.out.println("Scanner closed. Program finished.");
        }
    }
}
