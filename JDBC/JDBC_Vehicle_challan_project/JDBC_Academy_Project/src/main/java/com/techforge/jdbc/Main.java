package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final car_challan_details challans = new car_challan_details();

    // 1. Database Configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/vehicle_db";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "YOUR_MYSQL_PASSWORD";

    // 2. Database Connection Method
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }

    // 3. Main Method
    public static void main(String[] args) {
        System.out.println("Starting JDBC Application...");

        try (Connection connection = getConnection()) {
            System.out.println("Database Connected Successfully");
            System.out.println("Database Name: " + connection.getCatalog());
            System.out.println("Connection Status: " + !connection.isClosed());
        } catch (SQLException e) {
            System.out.println("Database Connection Failed");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please check MySQL service, database name, username and password");
            return;
        }

        boolean run = true;
        while (run) {
            System.out.println("\n===== VEHICLE CHALLAN JDBC MENU =====");
            System.out.println("1. Display all vehicle challans");
            System.out.println("2. Add vehicle challan record");
            System.out.println("3. Update vehicle challan details");
            System.out.println("4. Delete vehicle record");
            System.out.println("5. Display vehicles with Total Amount > 2000");
            System.out.println("6. Total number of records");
            System.out.println("7. Total number of challans based on chassis number");
            System.out.println("8. Average total challan amount");
            System.out.println("9. Total challans (count & amount)");
            System.out.println("10. Unique challan categories");
            System.out.println("0. Exit");

            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> challans.displayAll();
                case 2 -> {
                    int id = readInt("Vehicle ID: ");
                    String brand = readText("Brand: ");
                    String chais = readText("Chassis Number: ");
                    int count = readInt("Total No. of Challans: ");
                    String category = readText("Challan Category: ");
                    double catAmt = readDouble("Category Amount: ");
                    double totalAmt = readDouble("Total Amount: ");
                    String owner = readText("Vehicle Owner: ");
                    String mobile = readText("Owner Mobile Number: ");
                    challans.add(brand, id, chais, count, category, catAmt, totalAmt, owner, mobile);
                }
                case 3 -> {
                    int id = readInt("Vehicle ID to update: ");
                    int count = readInt("New Total No. of Challans: ");
                    String category = readText("New Challan Category: ");
                    double catAmt = readDouble("New Category Amount: ");
                    double totalAmt = readDouble("New Total Amount: ");
                    challans.updateChallan(id, count, category, catAmt, totalAmt);
                }
                case 4 -> challans.delete(readInt("Vehicle ID to delete: "));
                case 5 -> challans.displayVehiclesWithAmountAbove(2000);
                case 6 -> challans.displayTotalRecords();
                case 7 -> challans.displayChallansByChassis(readText("Enter Chassis Number: "));
                case 8 -> challans.displayAverageTotalAmount();
                case 9 -> challans.displayTotalChallans();
                case 10 -> challans.displayUniqueCategories();
                case 0 -> {
                    run = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid menu choice.");
            }
        }
        sc.close();
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(readText(prompt));
                if (v >= 0 && Double.isFinite(v)) return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Enter a valid non-negative number.");
        }
    }
}