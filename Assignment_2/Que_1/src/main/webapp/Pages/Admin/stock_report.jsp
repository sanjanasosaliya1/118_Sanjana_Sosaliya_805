<%-- 
    Document   : stock_report
    Created on : 29-Jan-2026, 11:00:35 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="Servlet.DBConnection"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>

<h2>Stock Report</h2>

<table border="1">
<tr>
    <th>Product</th>
    <th>Stock</th>
</tr>

<%
Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(
    "SELECT product_name, stock FROM product_master"
);
ResultSet rs = ps.executeQuery();

while(rs.next()){
%>
<tr>
    <td><%= rs.getString("product_name") %></td>
    <td><%= rs.getInt("stock") %></td>
</tr>
<% } %>
</table>
    </body>
</html>
