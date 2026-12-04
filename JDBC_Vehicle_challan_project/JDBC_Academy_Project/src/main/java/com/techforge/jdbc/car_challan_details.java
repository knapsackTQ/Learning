package com.techforge.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class car_challan_details {

    // 1. READ ALL
    public void displayAll() {
        String sql = "SELECT vehicle_id, Brand, chais_number, total_no_of_challans, " +
                     "challan_category, challan_category_amount, Total_amount, " +
                     "Vehicle_owner, Vehicle_owner_mobile_number " +
                     "FROM Car_challan_details ORDER BY vehicle_id";

        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-6s %-15s %-19s %-9s %-20s %-10s %-11s %-16s %-15s%n",
                    "ID", "BRAND", "CHASSIS NO", "CHALLANS", "CATEGORY", "CAT AMT", "TOTAL", "OWNER", "MOBILE");
            while (rs.next()) {
                System.out.printf("%-6d %-15s %-19s %-9d %-20s %-10.2f %-11.2f %-16s %-15s%n",
                        rs.getInt("vehicle_id"),
                        rs.getString("Brand"),
                        rs.getString("chais_number"),
                        rs.getInt("total_no_of_challans"),
                        rs.getString("challan_category"),
                        rs.getBigDecimal("challan_category_amount"),
                        rs.getBigDecimal("Total_amount"),
                        rs.getString("Vehicle_owner"),
                        rs.getString("Vehicle_owner_mobile_number"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 2. CREATE (INSERT)
    public void add(String brand, int vehicleId, String chaisNumber, int totalChallans,
                    String category, double categoryAmount, double totalAmount,
                    String owner, String mobile) {
        String sql = "INSERT INTO Car_challan_details " +
                     "(Brand, vehicle_id, chais_number, total_no_of_challans, challan_category, " +
                     "challan_category_amount, Total_amount, Vehicle_owner, Vehicle_owner_mobile_number) " +
                     "VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, brand);
            ps.setInt(2, vehicleId);
            ps.setString(3, chaisNumber);
            ps.setInt(4, totalChallans);
            ps.setString(5, category);
            ps.setBigDecimal(6, BigDecimal.valueOf(categoryAmount));
            ps.setBigDecimal(7, BigDecimal.valueOf(totalAmount));
            ps.setString(8, owner);
            ps.setString(9, mobile);
            System.out.println(ps.executeUpdate() + " vehicle record(s) inserted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    // 3. UPDATE (Update category, count, and total amount)
    public void updateChallan(int vehicleId, int newCount, String newCategory,
                              double newCatAmount, double newTotalAmount) {
        String sql = "UPDATE Car_challan_details " +
                     "SET total_no_of_challans=?, challan_category=?, challan_category_amount=?, Total_amount=? " +
                     "WHERE vehicle_id=?";

        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, newCount);
            ps.setString(2, newCategory);
            ps.setBigDecimal(3, BigDecimal.valueOf(newCatAmount));
            ps.setBigDecimal(4, BigDecimal.valueOf(newTotalAmount));
            ps.setInt(5, vehicleId);
            System.out.println(ps.executeUpdate() + " vehicle record(s) updated.");
        } catch (SQLException e) {
            error(e);
        }
    }

    // 4. DELETE
    public void delete(int vehicleId) {
        String sql = "DELETE FROM Car_challan_details WHERE vehicle_id=?";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, vehicleId);
            System.out.println(ps.executeUpdate() + " vehicle record(s) deleted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    // 5. FILTER BY AMOUNT > 2000
    public void displayVehiclesWithAmountAbove(double minAmount) {
        String sql = "SELECT vehicle_id, Brand, Vehicle_owner, challan_category, total_no_of_challans, Total_amount " +
                     "FROM Car_challan_details WHERE Total_amount > ? ORDER BY Total_amount DESC";

        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBigDecimal(1, BigDecimal.valueOf(minAmount));
            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-6s %-15s %-18s %-20s %-10s %-12s%n",
                        "ID", "BRAND", "OWNER", "CATEGORY", "CHALLANS", "TOTAL AMT");
                while (rs.next()) {
                    System.out.printf("%-6d %-15s %-18s %-20s %-10d %-12.2f%n",
                            rs.getInt("vehicle_id"),
                            rs.getString("Brand"),
                            rs.getString("Vehicle_owner"),
                            rs.getString("challan_category"),
                            rs.getInt("total_no_of_challans"),
                            rs.getBigDecimal("Total_amount"));
                }
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 6. TOTAL NUMBER OF RECORDS
    public void displayTotalRecords() {
        String sql = "SELECT COUNT(*) AS total_records FROM Car_challan_details";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Total number of vehicle records: " + rs.getInt("total_records"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 7. TOTAL NUMBER OF CHALLANS BASED ON CHASSIS NUMBER
    public void displayChallansByChassis(String chaisNumber) {
        String sql = "SELECT vehicle_id, Brand, Vehicle_owner, total_no_of_challans " +
                     "FROM Car_challan_details WHERE chais_number = ?";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, chaisNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Chassis: %s | Vehicle: %s (ID: %d) | Owner: %s | Total Challans: %d%n",
                            chaisNumber,
                            rs.getString("Brand"),
                            rs.getInt("vehicle_id"),
                            rs.getString("Vehicle_owner"),
                            rs.getInt("total_no_of_challans"));
                } else {
                    System.out.println("No vehicle found with chassis number: " + chaisNumber);
                }
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 8. AVERAGE TOTAL CHALLAN AMOUNT
    public void displayAverageTotalAmount() {
        String sql = "SELECT AVG(Total_amount) AS avg_amount FROM Car_challan_details";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.printf("Average Total Challan Amount: %.2f%n", rs.getDouble("avg_amount"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 9. TOTAL CHALLANS (BOTH COUNT AND AMOUNT)
    public void displayTotalChallans() {
        String sql = "SELECT SUM(total_no_of_challans) AS total_count, " +
                     "SUM(Total_amount) AS total_money " +
                     "FROM Car_challan_details";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Total Number of Challans : " + rs.getInt("total_count"));
                System.out.printf("Total Challan Amount     : %.2f%n", rs.getDouble("total_money"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    // 10. UNIQUE CHALLAN CATEGORIES
    public void displayUniqueCategories() {
        String sql = "SELECT DISTINCT challan_category FROM Car_challan_details ORDER BY challan_category";
        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("Unique Challan Categories:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("challan_category"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}