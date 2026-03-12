<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee List</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/employee.css">
</head>
<body>
    <div class="top-bar">
        <a href="${pageContext.request.contextPath}/logout" class="btn-logout">Logout</a>
    </div>

    <h2>Employee List</h2>
    <table>
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Contact</th>
            <th>Department</th><th>Designation</th>
        </tr>
        <c:forEach var="emp" items="${employees}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.email}</td>
                <td>${emp.contact}</td>
                <td>${emp.department}</td>
                <td>${emp.designation}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>

