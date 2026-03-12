<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Users (Paginated)</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allUsers.css">
</head>
<body>
    <!-- Back button top-right -->
    <div class="top-bar">
        <a href="${pageContext.request.contextPath}/admin" class="btn btn-back">Back</a>
    </div>

    <h2>All Users</h2>

    <table>
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Contact</th>
            <th>Department</th><th>Designation</th><th>Role</th><th>Actions</th>
        </tr>
        <c:forEach var="usr" items="${userPage.content}">
            <tr>
                <td>${usr.id}</td>
                <td>${usr.name}</td>
                <td>${usr.email}</td>
                <td>${usr.contact}</td>
                <td>${usr.department}</td>
                <td>${usr.designation}</td>
                <td>${usr.role}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/users/edit/${usr.id}" class="btn btn-edit">Edit</a>
                    <a href="${pageContext.request.contextPath}/admin/users/delete/${usr.username}?page=${currentPage}" class="btn btn-delete">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <div class="pagination">
        <c:if test="${!userPage.first}">
            <a href="${pageContext.request.contextPath}/admin/users/all?page=${currentPage - 1}">Previous</a>
        </c:if>

        Page ${currentPage + 1} of ${userPage.totalPages}

        <c:if test="${!userPage.last}">
            <a href="${pageContext.request.contextPath}/admin/users/all?page=${currentPage + 1}">Next</a>
        </c:if>
    </div>
</body>
</html>


