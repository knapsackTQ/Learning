//Write a Program that demonstrates that demonstrates handling both ArithmeticException and ArrayIndexOutOfBounds Exception with separate catch blocks.
package Homework.Day5;
public class MultipleCatchBlocks2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int a = 10;
        int b = 0;

        try {
            // This will throw ArithmeticException
            int result = a / b;
            System.out.println("Result: " + result);

            // This will throw ArrayIndexOutOfBoundsException
            System.out.println("Array element: " + arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Division by zero is not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception: Invalid array index.");
        }
    }
    
}
