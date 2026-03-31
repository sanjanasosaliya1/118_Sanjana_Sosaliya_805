<%-- 
    Document   : category
    Created on : 28-Jan-2026, 9:30:46 am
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
<h2>Category Master</h2>

<form action="<%= request.getContextPath() %>/CategoryServlet" method="post">
    <input type="hidden" name="action" value="add">

    Category Name:
    <input type="text" name="category_name" required>
    <br><br>

    Parent Category ID:
    <input type="text" name="parent_id">
    <br><br>

    <input type="submit" value="Add Category">
</form>

    </body>
</html>
