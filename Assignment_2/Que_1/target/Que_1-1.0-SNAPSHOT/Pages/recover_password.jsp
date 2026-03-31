<%-- 
    Document   : recover_password
    Created on : 28-Jan-2026, 8:44:20 am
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
        <h3>Security Question</h3>

<form action="<%= request.getContextPath() %>/CheckAnswerServlet" method="post">
    <b><%= session.getAttribute("question") %></b><br><br>

    <input type="text" name="answer" required>
    <br><br>

    <input type="submit" value="Submit">
</form>

    </body>
</html>
