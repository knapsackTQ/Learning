<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Student</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .form-group { margin-bottom: 14px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="email"], input[type="number"] {
            padding: 8px; width: 320px; box-sizing: border-box;
        }
        button, a.btn { padding: 8px 16px; text-decoration: none; cursor: pointer; }
        .error {
            background-color: #ffe6e6; color: #b30000;
            border: 1px solid #ff9999; padding: 10px;
            margin-bottom: 16px; max-width: 320px;
        }
    </style>
</head>
<body>

    <h2>Edit Student Details</h2>

    <c:if test="${not empty error}">
        <div class="error"><c:out value="${error}" /></div>
    </c:if>

    <form action="${pageContext.request.contextPath}/student-update" method="post">
        <input type="hidden" name="id" value="<c:out value='${student.id}' />" />

        <div class="form-group">
            <label for="full_name">Full Name</label>
            <input type="text" id="full_name" name="full_name" required
                   value="<c:out value='${student.fullName}' />" />
        </div>

        <div class="form-group">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" required
                   value="<c:out value='${student.email}' />" />
        </div>

        <div class="form-group">
            <label for="age">Age</label>
            <input type="number" id="age" name="age" min="15" max="100" required
                   value="<c:out value='${student.age}' />" />
        </div>

        <div class="form-group">
            <label for="course">Course</label>
            <input type="text" id="course" name="course" required
                   value="<c:out value='${student.course}' />" />
        </div>

        <button type="submit">Update Student</button>
        <a href="${pageContext.request.contextPath}/students" class="btn">Cancel</a>
    </form>

</body>
</html>