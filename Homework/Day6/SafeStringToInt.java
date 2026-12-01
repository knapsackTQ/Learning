package Homework.Day6;

import java.util.Scanner;

// Convert a String to int safely and handle invalid input.
public class SafeStringToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String input = sc.nextLine();

        try {
            int number = Integer.parseInt(input);
            System.out.println("Converted integer: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! '" + input + "' is not a valid integer.");
        }

        sc.close();
    }
}