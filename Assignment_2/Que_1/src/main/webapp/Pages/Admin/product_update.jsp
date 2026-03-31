<%-- 
    Document   : product_update
    Created on : 29-Jan-2026, 12:07:59 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="Servlet.DBConnection"%>
<%
int productId = 0;
String name = "", unit = "", image = "";
double price = 0;
int discount = 0, stock = 0, categoryId = 0;

String paramId = request.getParameter("product_id");
if(paramId != null){
    productId = Integer.parseInt(paramId);
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM product_master WHERE product_id=?");
    ps.setInt(1, productId);
    ResultSet rs = ps.executeQuery();
    if(rs.next()){
        name = rs.getString("product_name");
        price = rs.getDouble("price");
        unit = rs.getString("unit");
        discount = rs.getInt("discount");
        stock = rs.getInt("stock");
        categoryId = rs.getInt("category_id");
        image = rs.getString("image");
    }
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Product</title>
</head>
<body>
<h2>Update Product</h2>

<form action="<%= request.getContextPath() %>/ProductServlet" method="post" enctype="multipart/form-data">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="product_id" value="<%= productId %>">

    Name: <input type="text" name="product_name" value="<%= name %>" required><br><br>
    Price: <input type="text" name="price" value="<%= price %>" required><br><br>
    Unit: <input type="text" name="unit" value="<%= unit %>" required><br><br>
    Discount: <input type="text" name="discount" value="<%= discount %>" required><br><br>
    Stock: <input type="text" name="stock" value="<%= stock %>" required><br><br>
    Category ID: <input type="text" name="category_id" value="<%= categoryId %>" required><br><br>

    Current Image: 
    <% if(image != null && !image.isEmpty()){ %>
        <img src="uploads/<%= image %>" width="50"><br>
    <% } %>
    Upload New Image: <input type="file" name="image"><br><br>
    
    <input type="hidden" name="old_image" value="<%= image %>">


    <input type="submit" value="Update Product">
</form>

</body>
</html>


