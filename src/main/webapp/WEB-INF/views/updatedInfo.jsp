<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Updated User Info</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/updatedInfo.css">
</head>
<body>
    <a href="${pageContext.request.contextPath}/admin" class="btn-back">Back</a>

    <h2>User Information</h2>

    <c:if test="${not empty successMessage}">
        <div class="success-box">
            ${successMessage}
        </div>
    </c:if>

    <div class="details">
        <p><strong>ID:</strong> ${user.id}</p>
        <p><strong>Name:</strong> ${user.name}</p>
        <p><strong>Email:</strong> ${user.email}</p>
        <p><strong>Contact:</strong> ${user.contact}</p>
        <p><strong>Department:</strong> ${user.department}</p>
        <p><strong>Designation:</strong> ${user.designation}</p>
        <p><strong>Role:</strong> ${user.role}</p>
    </div>
</body>
</html>
