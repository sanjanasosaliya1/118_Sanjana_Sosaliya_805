<%-- 
    Document   : category_list
    Created on : 29-Jan-2026, 12:02:41 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="Servlet.DBConnection"%>
<!DOCTYPE html>
<html>
<head>
    <title>All Categories</title>
</head>
<body>
     <a href="category.jsp">Add</a>
<h2>All Categories</h2>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Parent ID</th>
        <th>Actions</th>
    </tr>
<%
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM category_master");
    ResultSet rs = ps.executeQuery();
    while(rs.next()){
        int categoryId = rs.getInt("category_id");
%>
    <tr>
        <td><%= categoryId %></td>
        <td><%= rs.getString("category_name") %></td>
        <td><%= rs.getInt("parent_category_id") %></td>
        <td>
            <a href="category_update.jsp?category_id=<%= categoryId %>">Edit</a> |
            <a href="CategoryServlet?action=delete&category_id=<%= categoryId %>"
               onclick="return confirm('Are you sure you want to delete this category?');">Delete</a>
        </td>
    </tr>
<% } %>
</table>
</body>
</html>
