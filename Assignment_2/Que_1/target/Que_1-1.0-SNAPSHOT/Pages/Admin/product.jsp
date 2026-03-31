<%-- 
    Document   : product
    Created on : 28-Jan-2026, 9:31:14 am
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
        <h2>Product Master</h2>

<form action="<%= request.getContextPath() %>/ProductServlet" 
      method="post" enctype="multipart/form-data">

    <input type="hidden" name="action" value="add">

    Name: <input type="text" name="product_name" required>
    <br><br>

    Price: <input type="text" name="price" required>
    <br><br>

    Unit: <input type="text" name="unit" required>
    <br><br>

    Discount: <input type="text" name="discount" required>
    <br><br>

    Stock: <input type="text" name="stock" required>
    <br><br>

    Category ID: <input type="text" name="category_id" required>
    <br><br>

    Image: <input type="file" name="image" required>
    <br><br>

    <input type="submit" value="Add Product">
</form>


    </body>
</html>
