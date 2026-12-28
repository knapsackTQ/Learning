<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.academy.model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registered Students</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        table { border-collapse: collapse; width: 80%; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #f4f4f4; }
        .success { color: #155724; background: #d4edda; padding: 10px; border-radius: 4px; width: 80%; }
    </style>
</head>
<body>

<h2>Registered Students</h2>

<% if ("true".equals(request.getParameter("success"))) { %>
    <div class="success">Student registered successfully!</div>
<% } %>

<p><a href="register.jsp">+ Register Another Student</a></p>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>
    </thead>
    <tbody>
        <%
            List<Student> students = (List<Student>) request.getAttribute("studentList");
            if (students != null && !students.isEmpty()) {
                for (Student s : students) {
        %>
        <tr>
            <td><%= s.getStudentId() %></td>
            <td><%= s.getFullName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getAge() %></td>
            <td><%= s.getCourse() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="5">No students registered yet.</td>
        </tr>
        <% } %>
    </tbody>
</table>

</body>
</html>