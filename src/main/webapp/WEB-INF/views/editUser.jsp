<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit User</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/editUser.css">
</head>
<body>
    <div class="top-bar">
        <a href="${pageContext.request.contextPath}/admin" class="btn-back">Back</a>
    </div>

    <h2>Edit User</h2>

    <!-- Success notification -->
    <c:if test="${not empty successMessage}">
        <div class="success-box">
            ${successMessage}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/admin/edit/${user.id}" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" value="${user.name}" required />

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" value="${user.email}" required />

        <label for="contact">Contact Number:</label>
        <input type="text" id="contact" name="contact" value="${user.contact}" required />

        <label for="department">Department:</label>
        <select id="department" name="department" required>
            <option value="">-- Select Department --</option>
            <option value="HR" ${user.department == 'HR' ? 'selected' : ''}>HR</option>
            <option value="FINANCE" ${user.department == 'FINANCE' ? 'selected' : ''}>Finance</option>
            <option value="IT" ${user.department == 'IT' ? 'selected' : ''}>IT</option>
            <option value="SALES" ${user.department == 'SALES' ? 'selected' : ''}>Sales</option>
            <option value="MARKETING" ${user.department == 'MARKETING' ? 'selected' : ''}>Marketing</option>
            <option value="OPERATIONS" ${user.department == 'OPERATIONS' ? 'selected' : ''}>Operations</option>
            <option value="ADMINISTRATION" ${user.department == 'ADMINISTRATION' ? 'selected' : ''}>Administration</option>
            <option value="LEGAL" ${user.department == 'LEGAL' ? 'selected' : ''}>Legal</option>
        </select>

        <label for="designation">Designation:</label>
        <input type="text" id="designation" name="designation" value="${user.designation}" required />

        <label for="role">Role:</label>
        <select id="role" name="role" required>
            <option value="">-- Select Role --</option>
            <option value="Admin" ${user.role == 'Admin' ? 'selected' : ''}>Admin</option>
            <option value="Employee" ${user.role == 'Employee' ? 'selected' : ''}>Employee</option>
        </select>

        <button type="submit" class="btn">Update User</button>
    </form>
</body>
</html>
