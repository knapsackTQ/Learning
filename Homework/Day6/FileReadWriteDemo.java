package Homework.Day6;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Write text to a file and read it back.
public class FileReadWriteDemo {
    public static void main(String[] args) {
        String fileName = "sample.txt";

        // 1. Write text to the file
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Hello, this is Day 6 Java File Handling!\n");
            writer.write("Writing and reading text files is simple.");
            writer.close();
            System.out.println("Successfully wrote to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // 2. Read text back from the file
        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);
            System.out.println("\nReading from " + fileName + ":");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}