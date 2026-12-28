package com.techforge.jdbc;

import java.sql.*;

/** DAO class: all SQL operations for the students table in practice_db1. */
public class StudentDAO {
    public void displayAll() {
        String sql = "SELECT student_name, course_id, course_name, fee, interested_subject FROM students";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.printf("%-20s %-12s %-20s %-10s %-20s%n",
                    "STUDENT NAME", "COURSE ID", "COURSE NAME", "FEE", "INTERESTED SUBJECT");
            while (rs.next()) {
                System.out.printf("%-20s %-12d %-20s %-10d %-20s%n",
                        rs.getString("student_name"),
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("fee"),
                        rs.getString("interested_subject"));
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    public void add(String studentName, int courseId, String courseName, int fee, String interestedSubject) {
        String sql = "INSERT INTO students(student_name, course_id, course_name, fee, interested_subject) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, studentName);
            ps.setInt(2, courseId);
            ps.setString(3, courseName);
            ps.setInt(4, fee);
            ps.setString(5, interestedSubject);
            System.out.println(ps.executeUpdate() + " student row(s) inserted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void updateCourse(String studentName, int courseId, String courseName) {
        String sql = "UPDATE students SET course_id=?, course_name=? WHERE student_name=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ps.setString(2, courseName);
            ps.setString(3, studentName);
            System.out.println(ps.executeUpdate() + " student row(s) updated.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void delete(String studentName) {
        String sql = "DELETE FROM students WHERE student_name=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, studentName);
            System.out.println(ps.executeUpdate() + " student row(s) deleted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void displayStudentsWithFeeAbove(int minFee) {
        String sql = "SELECT student_name, course_id, course_name, fee, interested_subject " +
                     "FROM students WHERE fee > ? ORDER BY fee DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, minFee);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-20s %-12s %-20s %-10s %-20s%n",
                        "STUDENT NAME", "COURSE ID", "COURSE NAME", "FEE", "INTERESTED SUBJECT");
                while (rs.next()) {
                    System.out.printf("%-20s %-12d %-20s %-10d %-20s%n",
                            rs.getString("student_name"),
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getInt("fee"),
                            rs.getString("interested_subject"));
                }
            }
        } catch (SQLException e) {
            error(e);
        }
    }

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}