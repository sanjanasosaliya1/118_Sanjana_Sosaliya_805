<%-- 
    Document   : frequent_clients
    Created on : 29-Jan-2026, 11:01:18 am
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

<h2>Clients Visited More Than 5 Times</h2>

<table border="1">
<tr>
    <th>User ID</th>
    <th>Visits</th>
</tr>

<%
Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(
    "SELECT user_id, visit_count FROM visit_log WHERE visit_count > 5"
);
ResultSet rs = ps.executeQuery();

while(rs.next()){
%>
<tr>
    <td><%= rs.getInt("user_id") %></td>
    <td><%= rs.getInt("visit_count") %></td>
</tr>
<% } %>
</table>
    </body>
</html>
