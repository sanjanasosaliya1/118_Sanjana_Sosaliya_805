<%-- 
    Document   : displayProducts
    Created on : 26-Feb-2026, 11:45:06 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<!DOCTYPE html>

<html>
<head>
    <title>All Products</title>
</head>
<body>

<h2>Product List</h2>

<table border="1" cellpadding="5">
    <tr>
        <th>Product Details</th>
        <th>Action</th>
    </tr>

<%
    List<String> products = (List<String>) request.getAttribute("products");

    if(products != null){
        for(String p : products){
            String id = p.split(" - ")[0];   // extract product id
%>
    <tr>
        <td><%= p %></td>
        <td>
            <a href="<%= request.getContextPath() %>/StoreServlet?action=edit&id=<%=id%>">Update</a> |
            <a href="<%= request.getContextPath() %>/StoreServlet?action=delete&id=<%=id%>" onclick="return confirm('Are you sure?')">Delete</a>
        </td>
    </tr>
<%
        }
    }
%>

</table>

<br>
<a href="AddProduct.jsp">Add New Product</a>

</body>
</html>
