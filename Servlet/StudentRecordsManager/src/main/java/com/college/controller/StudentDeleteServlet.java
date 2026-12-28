package com.college.controller;

import com.college.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {
    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        int id;
        try {
            id = Integer.parseInt(idParam != null ? idParam.trim() : "");
        } catch (NumberFormatException e) {
            redirectWithMessage(request, response, "error", "Invalid student ID.");
            return;
        }

        try {
            boolean deleted = studentDAO.deleteStudent(id);
            if (!deleted) {
                redirectWithMessage(request, response, "error", "Student with ID " + id + " was not found.");
                return;
            }

            redirectWithMessage(request, response, "success", "Student removed successfully.");

        } catch (SQLException e) {
            throw new ServletException("Database error while deleting student", e);
        }
    }

    private void redirectWithMessage(HttpServletRequest request, HttpServletResponse response,
                                     String type, String message) throws IOException {
        String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);
        response.sendRedirect(request.getContextPath() + "/students?" + type + "=" + encoded);
    }
}