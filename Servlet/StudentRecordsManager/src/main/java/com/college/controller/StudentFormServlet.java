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

@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {
    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            redirectWithError(request, response, "Missing student ID.");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParam.trim());
        } catch (NumberFormatException e) {
            redirectWithError(request, response, "Invalid student ID format.");
            return;
        }

        try {
            Student student = studentDAO.getStudentById(id);
            if (student == null) {
                redirectWithError(request, response, "Student with ID " + id + " was not found.");
                return;
            }

            request.setAttribute("student", student);
            request.getRequestDispatcher("/student-form.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Database error while loading student", e);
        }
    }

    private void redirectWithError(HttpServletRequest request, HttpServletResponse response, String msg)
            throws IOException {
        String encoded = URLEncoder.encode(msg, StandardCharsets.UTF_8);
        response.sendRedirect(request.getContextPath() + "/students?error=" + encoded);
    }
}