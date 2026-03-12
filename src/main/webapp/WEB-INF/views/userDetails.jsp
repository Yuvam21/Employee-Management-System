<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Details</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/userDetails.css">
</head>
<body>
    <div class="top-bar">
        <a href="${pageContext.request.contextPath}/admin" class="btn-back">Back</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <script>
            alert("${errorMessage}");
        </script>
    </c:if>

    <c:if test="${not empty user}">
        <div class="details">
            <h3>User Details</h3>
            <p><strong>ID:</strong> ${user.id}</p>
            <p><strong>Name:</strong> ${user.name}</p>
            <p><strong>Email:</strong> ${user.email}</p>
            <p><strong>Contact:</strong> ${user.contact}</p>
            <p><strong>Department:</strong> ${user.department}</p>
            <p><strong>Designation:</strong> ${user.designation}</p>
            <p><strong>Role:</strong> ${user.role}</p>
        </div>
    </c:if>
</body>
</html>
