package Homework.Day6;

import java.util.Scanner;

public class StudentValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rollNo = readInt(sc, "Roll No (positive number): ", 1, Integer.MAX_VALUE);
        int marks = readInt(sc, "Marks (0-100): ", 0, 100);

        System.out.println("Roll No: " + rollNo + " | Marks: " + marks);
        
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a whole number.");
                sc.next();
                continue;
            }
            int val = sc.nextInt();
            if (val >= min && val <= max) return val;
            System.out.println("Value must be between " + min + " and " + max + ".");
        }
    }
}
