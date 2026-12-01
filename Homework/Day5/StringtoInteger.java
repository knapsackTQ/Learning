//Accept a string and convert it to an integer.Handle invalid numeric input
package Homework.Day5;
public class StringtoInteger {
    public static void main(String[] args) {
        String str = "1234"; // Example input string
        try {
            int num = Integer.parseInt(str);
            System.out.println("Converted integer: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input: " + str);
        }
    }
    
}
