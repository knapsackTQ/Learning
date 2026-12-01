//Create a method that accepts a number and throws IllegalArgumentException if the number is zero or negative
package Homework.Day5;
public class PositiveNumberValidator {
    public static void validatePositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be strictly positive. Received: " + number);
        }
        System.out.println("Valid positive number: " + number);
    }

    public static void main(String[] args) {
        try {
            validatePositive(25);
            validatePositive(0); // Throws IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}
