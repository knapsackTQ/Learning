//Create a program where a finally block prints the cleanup message whether the try block succeeds or throws an exception
package Homework.Day5;
public class finallyDemonstration {
    public static void main(String[] args) {
        try {
            int data = 25 / 0; // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e );
        } finally {
            System.out.println("Cleanup message: Finally block executed.");
        }
    }
}
