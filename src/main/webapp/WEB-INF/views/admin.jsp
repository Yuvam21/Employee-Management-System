<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - User Management</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
    <!-- Unified container -->
    <div class="admin-container">
        <h2>Welcome Admin</h2>

        <!-- Button Bar -->
        <div class="button-bar">
            <a href="${pageContext.request.contextPath}/admin/users/add" class="btn">Add User</a>
            <a href="${pageContext.request.contextPath}/admin/users/all" class="btn">View All Users</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
        </div>

        <!-- Search Bar -->
        <div class="search-bar">
            <form action="${pageContext.request.contextPath}/admin/users/details" method="get" style="text-align:center;">
                <input type="text" name="id" placeholder="Enter Employee ID" required />
                <button type="submit">Search</button>
            </form>

            <c:if test="${not empty errorMessage}">
                <div style="margin-top:10px; padding:8px; 
                            background-color:#f8d7da; color:#721c24; 
                            border:1px solid #f5c6cb; border-radius:4px; 
                            display:inline-block; text-align:center;">
                    ${errorMessage}
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>



