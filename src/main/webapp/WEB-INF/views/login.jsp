<%@ taglib uri="jakarta.tags.core" prefix="c" %> 
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Employee Management System</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
    <!-- Heading above the form -->
    <div class="heading">Employee Management System</div>

    <div class="login-box">
        <h2>Login</h2>

        <!-- Show error message if login fails -->
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form action="login" method="post">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required />

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required />

            <input type="submit" value="Login" />
        </form>
    </div>
</body>
</html>
