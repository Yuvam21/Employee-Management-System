<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add User</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/addUser.css">
</head>
<body>
    <!-- Back button -->
    <div class="top-bar">
        <a href="${pageContext.request.contextPath}/admin" class="btn-back">Back</a>
    </div>

    <h2>Add User</h2>

    <form action="${pageContext.request.contextPath}/admin/users/add" method="post" autocomplete="off">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required />

        <label for="username">Username:</label>
        <input type="text" id="username" name="username" autocomplete="off" required />

        <label for="password">Password:</label>
        <input type="password" id="password" name="password" autocomplete="new-password" required />

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" required />

        <label for="contact">Contact Number:</label>
        <input type="text" id="contact" name="contact" required />

        <c:if test="${not empty errorMessage}">
            <div style="margin-top:5px; 
                        color:#dc3545; 
                        font-size:13px; 
                        font-weight:bold; 
                        text-align:left;">
                ${errorMessage}
            </div>
        </c:if>


        <label for="department">Department:</label>
        <select id="department" name="department" required>
            <option value="">-- Select Department --</option>
            <option value="HR">HR</option>
            <option value="FINANCE">Finance</option>
            <option value="IT">IT</option>
            <option value="SALES">Sales</option>
            <option value="MARKETING">Marketing</option>
            <option value="OPERATIONS">Operations</option>
            <option value="ADMINISTRATION">Administration</option>
            <option value="LEGAL">Legal</option>
        </select>

        <label for="designation">Designation:</label>
        <input type="text" id="designation" name="designation" required />

        <label for="role">Role:</label>
        <select id="role" name="role" required>
            <option value="">-- Select Role --</option>
            <option value="Admin">Admin</option>
            <option value="Employee">Employee</option>
        </select>

        <button type="submit" class="btn">Add User</button>
        
         <c:if test="${not empty successMessage}">
            <div style="margin-top:10px; 
                        color:#28a745; 
                        font-size:13px; 
                        font-weight:bold; 
                        text-align:left;">
                ${successMessage}
            </div>
        </c:if>
        
    </form>
</body>
</html>
