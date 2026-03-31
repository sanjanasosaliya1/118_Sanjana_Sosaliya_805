<%-- 
    Document   : login
    Created on : 22-Jan-2026, 11:43:00 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Fashion Store</title>
</head>
<body>
    <h2>Login</h2>

    <% String msg = request.getParameter("msg"); 
       if(msg != null){ %>
        <p style="color:red;"><%= msg %></p>
    <% } %>

    <form action="<%= request.getContextPath() %>/LoginServlet" method="post">
        <label>Login ID:</label>
        <input type="text" name="login_id" required>
        <br><br>

        <label>Password:</label>
        <input type="password" name="password" required>
        <br><br>

        <label>
            <input type="checkbox" name="remember_me"> Remember Me
        </label>
        <br><br>

        <input type="submit" value="Login">
    </form>

    <br>
    <a href="forgot_password.jsp">Forgot Password?</a> | 
    <a href="register.jsp">Register New User</a>
</body>
</html>
