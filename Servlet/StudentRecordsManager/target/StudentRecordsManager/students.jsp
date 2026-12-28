<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Records Manager</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        button, a.btn { padding: 6px 12px; text-decoration: none; cursor: pointer; }
        table { border-collapse: collapse; width: 100%; max-width: 900px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #f4f4f4; }
        .actions { display: flex; gap: 8px; align-items: center; }
        .alert-success {
            background-color: #e6ffed; color: #1a7f37;
            border: 1px solid #8ce99a; padding: 10px;
            margin-bottom: 16px; max-width: 900px;
        }
        .alert-error {
            background-color: #ffe6e6; color: #b30000;
            border: 1px solid #ff9999; padding: 10px;
            margin-bottom: 16px; max-width: 900px;
        }
    </style>
</head>
<body>

    <h2>Student Records Manager</h2>

    <c:if test="${not empty param.success}">
        <div class="alert-success"><c:out value="${param.success}" /></div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert-error"><c:out value="${param.error}" /></div>
    </c:if>

    <c:choose>
        <c:when test="${empty students}">
            <p>No students found.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Full Name</th>
                        <th>Email</th>
                        <th>Age</th>
                        <th>Course</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="student" items="${students}">
                        <tr>
                            <td><c:out value="${student.id}" /></td>
                            <td><c:out value="${student.fullName}" /></td>
                            <td><c:out value="${student.email}" /></td>
                            <td><c:out value="${student.age}" /></td>
                            <td><c:out value="${student.course}" /></td>
                            <td class="actions">
                                <a href="${pageContext.request.contextPath}/student-form?id=${student.id}" class="btn">Edit</a>

                                <form action="${pageContext.request.contextPath}/student-delete" method="post"
                                      onsubmit="return confirm('Remove this student?');">
                                    <input type="hidden" name="id" value="${student.id}" />
                                    <button type="submit">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</body>
</html>