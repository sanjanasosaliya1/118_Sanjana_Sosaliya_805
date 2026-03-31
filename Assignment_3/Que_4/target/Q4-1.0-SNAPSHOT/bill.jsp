<%-- 
    Document   : bill
    Created on : 12 Mar 2026, 10:45:20 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Final Bill</title>
    </head>
    <body>
        <h1>Final Bill</h1>
        Total Amount: ₹ <%= request.getAttribute("total") %>
    
        <br><br>
        <a href="cart.jsp">Shop Again</a>
    </body>
</html>
