package com.academy.controller;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

@WebServlet("/register")
public class RegisterStudentServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Student> studentList = studentDAO.getAllStudents();
            request.setAttribute("studentList", studentList);
            request.getRequestDispatcher("students.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("errorMessage", "Database error while loading students: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageStr = request.getParameter("age");
        String course = request.getParameter("course");

        String error = validateInputs(fullName, email, ageStr, course);

        if (error != null) {
            request.setAttribute("errorMessage", error);
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        int age = Integer.parseInt(ageStr.trim());
        Student student = new Student(fullName.trim(), email.trim(), age, course.trim());

        try {
            studentDAO.addStudent(student);
            response.sendRedirect(request.getContextPath() + "/register?success=true");
        } catch (SQLIntegrityConstraintViolationException e) {
            request.setAttribute("errorMessage", "Registration failed: A student with this email already exists.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("errorMessage", "Database error: Unable to save student record. (" + e.getMessage() + ")");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    private String validateInputs(String fullName, String email, String ageStr, String course) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "Full name is required.";
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            return "A valid email address is required.";
        }
        if (ageStr == null || ageStr.trim().isEmpty()) {
            return "Age is required.";
        }
        try {
            int age = Integer.parseInt(ageStr.trim());
            if (age < 16 || age > 100) {
                return "Age must be between 16 and 100.";
            }
        } catch (NumberFormatException e) {
            return "Age must be a valid whole number.";
        }
        if (course == null || course.trim().isEmpty()) {
            return "Please select or enter a course.";
        }
        return null;
    }
}