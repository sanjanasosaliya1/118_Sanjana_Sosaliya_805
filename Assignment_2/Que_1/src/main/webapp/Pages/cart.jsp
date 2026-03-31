<%-- 
    Document   : cart
    Created on : 28-Jan-2026, 9:08:46 am
    Author     : root
--%>

<%@page import="Servlet.DBConnection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
 <%@page import="java.util.*,java.sql.*"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
<h2>Your Cart</h2>

<%
ArrayList<Integer> cart =
    (ArrayList<Integer>) session.getAttribute("cart");

if (cart == null || cart.isEmpty()) {
    out.println("Cart is empty");
    return;
}

Connection con = DBConnection.getConnection();
int total = 0;

for (int pid : cart) {
    PreparedStatement ps = con.prepareStatement(
        "SELECT product_name, price, discount FROM product_master WHERE product_id=?");
    ps.setInt(1, pid);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        int price = rs.getInt("price");
        int discount = rs.getInt("discount");
        int finalPrice = price - (price * discount / 100);
        total += finalPrice;
%>
    <%= rs.getString("product_name") %> - ₹<%= finalPrice %><br>
<%
    }
}
%>

<hr>
<b>Total: ₹<%= total %></b>

<form action="<%= request.getContextPath() %>/PlaceOrderServlet" method="post">
    <input type="submit" value="Place Order">
</form>

    </body>
</html>
