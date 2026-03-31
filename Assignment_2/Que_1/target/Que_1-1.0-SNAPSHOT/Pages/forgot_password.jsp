<%-- 
    Document   : forgot_password
    Created on : 22-Jan-2026, 11:55:09 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password</title>
</head>
<body>
    <h2>Recover Password</h2>

    <form action="<%= request.getContextPath() %>/ForgotPasswordServlet" method="post">
        <label>Login ID:</label>
        <input type="text" name="login_id" required>
        <br><br>
        <input type="submit" value="Recover Password">
    </form>

    <br>
    <a href="login.jsp">Back to Login</a>
</body>
</html>

