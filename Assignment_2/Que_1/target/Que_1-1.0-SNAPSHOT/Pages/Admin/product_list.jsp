<%-- 
    Document   : product_list
    Created on : 29-Jan-2026, 12:03:15 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="Servlet.DBConnection"%>
<!DOCTYPE html>
<html>
<head>
    <title>All Products</title>
</head>
<body>
     <a href="product.jsp">Add</a>
<h2>All Products</h2>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Price</th>
        <th>Unit</th>
        <th>Discount</th>
        <th>Stock</th>
        <th>Category ID</th>
        <th>Image</th>
        <th>Actions</th>
    </tr>
<%
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM product_master");
    ResultSet rs = ps.executeQuery();
    while(rs.next()){
        int productId = rs.getInt("product_id");
%>
    <tr>
        <td><%= productId %></td>
        <td><%= rs.getString("product_name") %></td>
        <td><%= rs.getDouble("price") %></td>
        <td><%= rs.getString("unit") %></td>
        <td><%= rs.getInt("discount") %></td>
        <td><%= rs.getInt("stock") %></td>
        <td><%= rs.getInt("category_id") %></td>
        <td>
            <img src="../uploads/<%= rs.getString("image") %>" width="50">
        </td>
        <td>
            <a href="product_update.jsp?product_id=<%= productId %>">Edit</a> |
            <a href="ProductServlet?action=delete&product_id=<%= productId %>"
               onclick="return confirm('Are you sure you want to delete this product?');">Delete</a>
        </td>
    </tr>
<% } %>
</table>
</body>
</html>
