package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CategoryServlet", urlPatterns = {"/CategoryServlet"})
public class CategoryServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps;
            if ("add".equalsIgnoreCase(action)) {
                ps = con.prepareStatement("INSERT INTO category_master(category_name,parent_category_id) VALUES(?,?)");
                ps.setString(1, request.getParameter("category_name"));
                ps.setString(2, request.getParameter("parent_id"));
                ps.executeUpdate();
                response.sendRedirect(request.getContextPath() + "/Pages/category_list.jsp");


            } else if ("update".equalsIgnoreCase(action)) {
                ps = con.prepareStatement("UPDATE category_master SET category_name=?, parent_category_id=? WHERE category_id=?");
                ps.setString(1, request.getParameter("category_name"));
                ps.setString(2, request.getParameter("parent_id"));
                ps.setInt(3, Integer.parseInt(request.getParameter("category_id")));
                ps.executeUpdate();
response.sendRedirect(request.getContextPath() + "/Pages/category_list.jsp");

            } else if ("delete".equalsIgnoreCase(action)) {
                ps = con.prepareStatement("DELETE FROM category_master WHERE category_id=?");
                ps.setInt(1, Integer.parseInt(request.getParameter("category_id")));
                ps.executeUpdate();
response.sendRedirect(request.getContextPath() + "/Pages/category_list.jsp");

            } else { // Find
                int id = Integer.parseInt(request.getParameter("category_id"));
                ps = con.prepareStatement("SELECT * FROM category_master WHERE category_id=?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                PrintWriter out = response.getWriter();
                if (rs.next()) {
                    out.println("Category Name: " + rs.getString("category_name") + "<br>");
                    out.println("Parent ID: " + rs.getString("parent_category_id") + "<br>");
                } else {
                    out.println("Category not found");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
