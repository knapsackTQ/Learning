import java.util.Scanner;

public class StudentAssessment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] subjects = {"Java", "Database", "Web Technology", "Computer Networks", "Software Testing"};
        double classTotalAverage = 0;

        for (int s = 1; s <= 10; s++) {
            System.out.println("\n=== Student " + s + " of 10 ===");
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            if (name.trim().equals("")) {
                System.out.println("Error: Name cannot be blank.");
                s--;
                continue;
            }

            int[] marks = new int[5];
            boolean validMarks = true;

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter marks for " + subjects[i] + " (0-100): ");
                marks[i] = sc.nextInt();

                if (marks[i] < 0 || marks[i] > 100) {
                    System.out.println("Error: Marks must be between 0 and 100.");
                    validMarks = false;
                    break;
                }
            }
            sc.nextLine();

            if (!validMarks) {
                s--;
                continue;
            }

            int total = calculateTotal(marks);
            double average = calculateAverage(total, marks.length);
            boolean passed = checkPass(marks);
            String grade = calculateGrade(average, passed);
            int highestIndex = findHighestIndex(marks);
            int lowestIndex = findLowestIndex(marks);

            classTotalAverage = classTotalAverage + average;

            System.out.println("\n--- RESULT SUMMARY ---");
            System.out.println("Student Name: " + name);
            System.out.println("Total Marks: " + total + " / 500");
            System.out.println("Average: " + average);
            if (passed) {
                System.out.println("Status: PASS");
            } else {
                System.out.println("Status: FAIL");
            }
            System.out.println("Grade: " + grade);
            System.out.println("Strongest Subject: " + subjects[highestIndex] + " (" + marks[highestIndex] + ")");
            System.out.println("Weakest Subject: " + subjects[lowestIndex] + " (" + marks[lowestIndex] + ")");
            System.out.println("----------------------");
        }

        double classAverage = classTotalAverage / 10;
        System.out.println("\nClass Average (10 Students): " + classAverage);
        sc.close();
    }

    public static int calculateTotal(int[] marks) {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }
        return sum;
    }

    public static double calculateAverage(int total, int count) {
        return (double) total / count;
    }

    public static boolean checkPass(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }

    public static String calculateGrade(double average, boolean passed) {
        if (!passed) {
            return "F";
        }
        if (average >= 85) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 55) {
            return "C";
        } else {
            return "D";
        }
    }

    public static int findHighestIndex(int[] marks) {
        int maxIndex = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public static int findLowestIndex(int[] marks) {
        int minIndex = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }
}
