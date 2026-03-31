<%-- 
    Document   : shop
    Created on : 28-Jan-2026, 9:07:16 am
    Author     : root
--%>

<%@page import="Servlet.DBConnection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="java.sql.Connection"%>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
<h2>Shop Products</h2>

<%
Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(
    "SELECT * FROM product_master WHERE stock > 0");
ResultSet rs = ps.executeQuery();

while(rs.next()) {
%>
<form action="<%= request.getContextPath() %>/AddToCartServlet" method="post">
    <b><%= rs.getString("product_name") %></b><br>
    Price: ₹<%= rs.getInt("price") %><br>
    Discount: <%= rs.getInt("discount") %>%<br>

    <input type="hidden" name="product_id" value="<%= rs.getInt("product_id") %>">
    <input type="submit" value="Add to Cart">
</form>
<hr>
<% } %>

    </body>
</html>
