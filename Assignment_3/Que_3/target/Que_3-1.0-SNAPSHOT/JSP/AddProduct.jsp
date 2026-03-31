<%-- 
    Document   : AddProduct
    Created on : 26-Feb-2026, 11:38:54 am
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
       <h2>Add Category</h2>
        <form action="<%= request.getContextPath() %>/StoreServlet" method="post">
            <input type="hidden" name="action" value="addCategory">
            Category Name: <input type="text" name="categoryName">
            <input type="submit" value="Add Category">
        </form>

        <hr>

        <h2>Add Product</h2>
        <form action="<%= request.getContextPath() %>/StoreServlet" method="post">
            <input type="hidden" name="action" value="addProduct">
            Product Name: <input type="text" name="productName"><br>
            Price: <input type="text" name="price"><br>
            Stock: <input type="text" name="stock"><br>
            Category ID: <input type="text" name="categoryId"><br>
            <input type="submit" value="Add Product">
        </form>
    </body>
</html>
