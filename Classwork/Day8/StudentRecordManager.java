import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    String email;
    String course;

    // Constructor
    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Convert student details into comma-separated format
    public String toFileString() {
        return id + "," + name + "," + email + "," + course;
    }

    // Display student details
    public void display() {
        System.out.println("----------------------------");
        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Email      : " + email);
        System.out.println("Course     : " + course);
        System.out.println("----------------------------");
    }
}

public class StudentRecordManager {

    static final String FILE_NAME = "students.txt";
    static Scanner sc = new Scanner(System.in);

    // Read all student records from file
    static ArrayList<Student> readRecords() {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader br =
                 new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    System.out.println("Skipping invalid record.");
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);

                    Student s = new Student(
                        id, data[1], data[2], data[3]
                    );

                    students.add(s);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping record with invalid ID.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return students;
    }

    // Add new student record
    static void addRecord() {

        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                System.out.println("ID must be positive.");
                return;
            }

            // Check duplicate ID
            ArrayList<Student> students = readRecords();

            for (Student s : students) {
                if (s.id == id) {
                    System.out.println("Student ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Student Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter Course: ");
            String course = sc.nextLine().trim();

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                System.out.println("All fields are required.");
                return;
            }

            // Simple CSV format: commas are not allowed in fields
            if (name.contains(",") || email.contains(",")
                    || course.contains(",")) {
                System.out.println("Commas are not allowed in fields.");
                return;
            }

            Student student = new Student(id, name, email, course);

            // Append mode prevents overwriting existing records
            try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter(FILE_NAME, true))) {

                bw.write(student.toFileString());
                bw.newLine();

                System.out.println("Student record added successfully!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a numeric value.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // View all student records
    static void viewRecords() {

        ArrayList<Student> students = readRecords();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n===== ALL STUDENT RECORDS =====");

        for (Student s : students) {
            s.display();
        }
    }

    // Search student by ID
    static void searchByID() {

        try {
            System.out.print("Enter Student ID to search: ");
            int searchID = Integer.parseInt(sc.nextLine());

            ArrayList<Student> students = readRecords();

            boolean found = false;

            for (Student s : students) {

                if (s.id == searchID) {
                    System.out.println("\nStudent Record Found:");
                    s.display();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student record not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        }
    }

    // Main method
    public static void main(String[] args) {

        System.out.println("===== STUDENT RECORD FILE MANAGER =====");

        // Read file when application starts
        ArrayList<Student> students = readRecords();

        if (students.isEmpty()) {
            System.out.println("No existing student records.");
        } else {
            System.out.println("Existing records loaded: " +
                               students.size());
        }

        int choice = 0;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Records");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");
            System.out.println("==========================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addRecord();
                        break;

                    case 2:
                        viewRecords();
                        break;

                    case 3:
                        searchByID();
                        break;

                    case 4:
                        System.out.println("Exiting application...");
                        break;

                    default:
                        System.out.println(
                            "Invalid choice! Select 1 to 4."
                        );
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}

