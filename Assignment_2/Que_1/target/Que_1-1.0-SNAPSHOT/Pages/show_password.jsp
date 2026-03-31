<%-- 
    Document   : show_password
    Created on : 28-Jan-2026, 8:54:26 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h2>Password Recovery</h2>

    <%
        String password = request.getParameter("pwd");
        if (password == null) {
    %>
        <p style="color:red;">Invalid access!</p>
    <%
        } else {
    %>
        <p><b>Your Password is:</b></p>
        <h3 style="color:green;"><%= password %></h3>
    <%
        }
    %>

    <br><br>
    <a href="login.jsp">Go to Login</a>
    </body>
</html>
