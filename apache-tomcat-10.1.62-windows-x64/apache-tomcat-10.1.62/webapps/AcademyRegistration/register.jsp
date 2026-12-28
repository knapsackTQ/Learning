<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Academy Student Registration</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .form-box { max-width: 400px; padding: 20px; border: 1px solid #ccc; border-radius: 6px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input, select { width: 100%; padding: 8px; box-sizing: border-box; }
        .error { color: #b00020; background: #fdecea; padding: 10px; border-radius: 4px; margin-bottom: 15px; }
        button { padding: 10px 15px; background: #0056b3; color: white; border: none; border-radius: 4px; cursor: pointer; }
    </style>
</head>
<body>

<div class="form-box">
    <h2>Student Registration</h2>

    <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
    <% if (errorMessage != null) { %>
        <div class="error"><%= errorMessage %></div>
    <% } %>

    <form action="<%= request.getContextPath() %>/register" method="post">
        <div class="form-group">
            <label for="full_name">Full Name *</label>
            <input type="text" id="full_name" name="full_name"
                   value="<%= request.getParameter("full_name") != null ? request.getParameter("full_name") : "" %>" required>
        </div>

        <div class="form-group">
            <label for="email">Email *</label>
            <input type="email" id="email" name="email"
                   value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>" required>
        </div>

        <div class="form-group">
            <label for="age">Age (16–100) *</label>
            <input type="number" id="age" name="age" min="16" max="100"
                   value="<%= request.getParameter("age") != null ? request.getParameter("age") : "" %>" required>
        </div>

        <div class="form-group">
            <label for="course">Course *</label>
            <select id="course" name="course" required>
                <option value="">-- Select a Course --</option>
                <option value="Java Full Stack">Java Full Stack</option>
                <option value="Data Science">Data Science</option>
                <option value="Cloud Computing">Cloud Computing</option>
                <option value="Cybersecurity">Cybersecurity</option>
            </select>
        </div>

        <button type="submit">Register Student</button>
    </form>

    <p><a href="<%= request.getContextPath() %>/register">View Registered Students</a></p>
</div>

</body>
</html>