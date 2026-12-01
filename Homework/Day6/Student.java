//Accept a student's full name,roll number and marks using Scanner
package Homework.Day6;
import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Full Name:");
        String name = sc.nextLine();

        System.out.println("Roll No:");
        int RollNO = sc.nextInt();

        System.out.println("Marks:");
        int Marks = sc.nextInt();

    }
}


