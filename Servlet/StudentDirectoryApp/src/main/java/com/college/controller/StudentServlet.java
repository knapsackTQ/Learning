package com.college.controller;

import com.college.dao.StudentDAO;
import com.college.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        try {
            List<Student> studentList;
            if (keyword == null || keyword.trim().isEmpty()) {
                studentList = studentDAO.getAllStudents();
            } else {
                studentList = studentDAO.searchStudents(keyword.trim());
            }

            request.setAttribute("students", studentList);
            request.getRequestDispatcher("/students.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Database error while fetching students", e);
        }
    }
}