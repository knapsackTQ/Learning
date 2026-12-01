//Write a method that declares IOException using throws. 
// In the caller, handle it with try-catch. You may simulate the exception with a method that throws new IOException.
package Homework.Day5;
import java.io.IOException;

public class CheckedExceptionPropagation {
    // Declares IOException using 'throws' to propagate it to the caller
    public static void simulateFileRead(boolean fileMissing) throws IOException {
        if (fileMissing) {
            throw new IOException("Failed to read file: data.txt not found.");
        }
        System.out.println("File read successfully.");
    }

    public static void main(String[] args) {
        // Caller handles the propagated checked exception using try-catch
        try {
            simulateFileRead(false);
            simulateFileRead(true);
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}