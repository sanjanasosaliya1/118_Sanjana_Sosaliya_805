<%-- 
    Document   : category_update
    Created on : 29-Jan-2026, 12:07:41 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="Servlet.DBConnection"%>
<%
int categoryId = 0;
String categoryName = "";
int parentId = 0;

String paramId = request.getParameter("category_id");
if(paramId != null){
    categoryId = Integer.parseInt(paramId);
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM category_master WHERE category_id=?");
    ps.setInt(1, categoryId);
    ResultSet rs = ps.executeQuery();
    if(rs.next()){
        categoryName = rs.getString("category_name");
        parentId = rs.getInt("parent_category_id");
    }
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Category</title>
</head>
<body>
<h2>Update Category</h2>

<form action="<%= request.getContextPath() %>/CategoryServlet" method="post">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="category_id" value="<%= categoryId %>">

    Name: <input type="text" name="category_name" value="<%= categoryName %>" required><br><br>
    Parent ID: <input type="text" name="parent_id" value="<%= parentId %>"><br><br>

    <input type="submit" value="Update Category">
</form>

</body>
</html>

