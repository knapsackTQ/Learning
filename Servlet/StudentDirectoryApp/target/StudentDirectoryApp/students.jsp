<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Directory</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { margin-bottom: 20px; }
        input[type="text"] { padding: 8px; width: 280px; }
        button, a.btn { padding: 8px 14px; text-decoration: none; cursor: pointer; }
        table { border-collapse: collapse; width: 100%; max-width: 800px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #f4f4f4; }
    </style>
</head>
<body>

    <h2>Student Directory</h2>

    <!-- Search form submitting GET request to /students?keyword=... -->
    <form action="${pageContext.request.contextPath}/students" method="get">
        <input type="text"
               name="keyword"
               placeholder="Search by name or course..."
               value="<c:out value='${param.keyword}'/>" />
        <button type="submit">Search</button>
        <a href="${pageContext.request.contextPath}/students" class="btn">Reset</a>
    </form>

    <c:choose>
        <c:when test="${empty students}">
            <p>No matching students found.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Course</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="student" items="${students}">
                        <tr>
                            <td><c:out value="${student.id}" /></td>
                            <td><c:out value="${student.name}" /></td>
                            <td><c:out value="${student.email}" /></td>
                            <td><c:out value="${student.course}" /></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

</body>
</html>