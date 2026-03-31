<%-- 
    Document   : currency
    Created on : 26-Feb-2026, 11:06:22 am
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
        <form action="<%= request.getContextPath() %>/CurrencyServlet" method="post">
            From Currency: <input type="text" name="from"><br><br>
            To Currency: <input type="text" name="to"><br><br>
            Amount: <input type="text" name="amount"><br><br>
            <input type="submit" value="Convert">
        </form>
    </body>
</html>
