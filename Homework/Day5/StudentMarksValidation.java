//Create a custom InvalidMarksException. Accept marks from 0 to 100; reject values outside the range and display a clear message
package Homework.Day5;
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class StudentMarksValidation {
    public static void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid Marks (" + marks + "): Marks must be between 0 and 100.");
        }
        System.out.println("Marks recorded successfully: " + marks);
    }

    public static void main(String[] args) {
        int[] testScores = {88, 105, -5};

        for (int score : testScores) {
            try {
                validateMarks(score);
            } catch (InvalidMarksException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }
        }
    }
}