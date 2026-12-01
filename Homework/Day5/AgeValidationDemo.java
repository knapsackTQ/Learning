//Create a checked custom exception. Reject ages below 18 and print the custom exception message.
// Checked custom exception (extends Exception)
package Homework.Day5;
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class AgeValidationDemo {
    public static void verifyVoterAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Access Denied: Age " + age + " is below the minimum requirement of 18.");
        }
        System.out.println("Eligible to vote. Age: " + age);
    }

    public static void main(String[] args) {
        try {
            verifyVoterAge(21);
            verifyVoterAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}