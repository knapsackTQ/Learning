package com.college.controller;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {
    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageParam = request.getParameter("age");
        String course = request.getParameter("course");

        int id;
        try {
            id = Integer.parseInt(idParam != null ? idParam.trim() : "");
        } catch (NumberFormatException e) {
            String encoded = URLEncoder.encode("Invalid student ID.", StandardCharsets.UTF_8);
            response.sendRedirect(request.getContextPath() + "/students?error=" + encoded);
            return;
        }

        Student student = new Student();
        student.setId(id);
        student.setFullName(fullName != null ? fullName.trim() : "");
        student.setEmail(email != null ? email.trim() : "");
        student.setCourse(course != null ? course.trim() : "");

        if (student.getFullName().isEmpty() || student.getEmail().isEmpty() || student.getCourse().isEmpty()) {
            forwardWithError(request, response, student, "All fields (Full Name, Email, Age, and Course) are required.");
            return;
        }

        if (!student.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            forwardWithError(request, response, student, "Please enter a valid email address.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageParam != null ? ageParam.trim() : "");
            if (age < 15 || age > 100) {
                forwardWithError(request, response, student, "Age must be between 15 and 100.");
                return;
            }
            student.setAge(age);
        } catch (NumberFormatException e) {
            forwardWithError(request, response, student, "Age must be a valid number.");
            return;
        }

        try {
            boolean updated = studentDAO.updateStudent(student);
            if (!updated) {
                String encoded = URLEncoder.encode("Cannot update: Student ID " + id + " does not exist.", StandardCharsets.UTF_8);
                response.sendRedirect(request.getContextPath() + "/students?error=" + encoded);
                return;
            }

            String encoded = URLEncoder.encode("Student updated successfully.", StandardCharsets.UTF_8);
            response.sendRedirect(request.getContextPath() + "/students?success=" + encoded);

        } catch (SQLIntegrityConstraintViolationException e) {
            forwardWithError(request, response, student, "That email address is already registered to another student.");
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState()) || e.getErrorCode() == 1062) {
                forwardWithError(request, response, student, "That email address is already registered to another student.");
            } else {
                throw new ServletException("Database error while updating student", e);
            }
        }
    }

    private void forwardWithError(HttpServletRequest request, HttpServletResponse response,
                                  Student student, String errorMessage)
            throws ServletException, IOException {
        request.setAttribute("student", student);
        request.setAttribute("error", errorMessage);
        request.getRequestDispatcher("/student-form.jsp").forward(request, response);
    }
}