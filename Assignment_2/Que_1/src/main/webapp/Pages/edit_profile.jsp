<%-- 
    Document   : edit_profile
    Created on : 29-Jan-2026, 11:36:52 am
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

<%
Integer userId = (Integer) session.getAttribute("userId");
if(userId == null){
    response.sendRedirect("login.jsp");
    return;
}

Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement(
    "SELECT * FROM user_master WHERE user_id=?"
);
ps.setInt(1, userId);
ResultSet rs = ps.executeQuery();
rs.next();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
</head>
<body>

<h2>Edit Profile</h2>

<form action="<%=request.getContextPath()%>/EditProfileServlet" method="post">

Username:
<input type="text" name="username" value="<%=rs.getString("username")%>" required><br><br>

Email:
<input type="email" name="email" value="<%=rs.getString("email")%>" required><br><br>

Phone:
<input type="text" name="phone" value="<%=rs.getString("phone")%>"><br><br>

Address:
<textarea name="address"><%=rs.getString("address")%></textarea><br><br>

City:
<input type="text" name="city" value="<%=rs.getString("city")%>"><br><br>

State:
<input type="text" name="state" value="<%=rs.getString("state")%>"><br><br>

Country:
<input type="text" name="country" value="<%=rs.getString("country")%>"><br><br>

PIN:
<input type="text" name="pin" value="<%=rs.getString("pin")%>"><br><br>

Date of Birth:
<input type="date" name="dob" value="<%= rs.getDate("dob") != null ? rs.getDate("dob") : "" %>">
<br><br>


<input type="submit" value="Update Profile">

</form>

</body>
</html>
    </body>
</html>
