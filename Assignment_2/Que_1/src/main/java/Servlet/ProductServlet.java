package Servlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet(name = "ProductServlet", urlPatterns = {"/ProductServlet"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 15
)
public class ProductServlet extends HttpServlet {

    private final String uploadPath =
        "/root/sem8_118/Java/Assignment_2/Que_1/src/main/webapp/Pages/uploads";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps;

            /* ===================== ADD PRODUCT ===================== */
            if ("add".equalsIgnoreCase(action)) {

                Part filePart = request.getPart("image");
                String fileName = new File(filePart.getSubmittedFileName()).getName();
                filePart.write(uploadPath + File.separator + fileName);

                ps = con.prepareStatement(
                    "INSERT INTO product_master(product_name, price, unit, discount, stock, category_id, image) VALUES (?,?,?,?,?,?,?)"
                );
                ps.setString(1, request.getParameter("product_name"));
                ps.setDouble(2, Double.parseDouble(request.getParameter("price")));
                ps.setString(3, request.getParameter("unit"));
                ps.setInt(4, Integer.parseInt(request.getParameter("discount")));
                ps.setInt(5, Integer.parseInt(request.getParameter("stock")));
                ps.setInt(6, Integer.parseInt(request.getParameter("category_id")));
                ps.setString(7, fileName);
                ps.executeUpdate();

                response.sendRedirect(request.getContextPath() + "/Pages/product_list.jsp");
            }

            /* ===================== UPDATE PRODUCT ===================== */
            else if ("update".equalsIgnoreCase(action)) {

                String imageName = request.getParameter("old_image");

                Part filePart = request.getPart("image");
                if (filePart != null && filePart.getSize() > 0) {
                    imageName = new File(filePart.getSubmittedFileName()).getName();
                    filePart.write(uploadPath + File.separator + imageName);
                }

                ps = con.prepareStatement(
                    "UPDATE product_master SET product_name=?, price=?, unit=?, discount=?, stock=?, category_id=?, image=? WHERE product_id=?"
                );
                ps.setString(1, request.getParameter("product_name"));
                ps.setDouble(2, Double.parseDouble(request.getParameter("price")));
                ps.setString(3, request.getParameter("unit"));
                ps.setInt(4, Integer.parseInt(request.getParameter("discount")));
                ps.setInt(5, Integer.parseInt(request.getParameter("stock")));
                ps.setInt(6, Integer.parseInt(request.getParameter("category_id")));
                ps.setString(7, imageName);
                ps.setInt(8, Integer.parseInt(request.getParameter("product_id")));

                ps.executeUpdate();

                response.sendRedirect(request.getContextPath() + "/Pages/Admin/product_list.jsp");
            }

            /* ===================== DELETE PRODUCT ===================== */
            else if ("delete".equalsIgnoreCase(action)) {

                ps = con.prepareStatement("DELETE FROM product_master WHERE product_id=?");
                ps.setInt(1, Integer.parseInt(request.getParameter("product_id")));
                ps.executeUpdate();

                response.sendRedirect(request.getContextPath() + "/Pages/product_list.jsp");
            }

            /* ===================== FIND PRODUCT ===================== */
            else {
                int id = Integer.parseInt(request.getParameter("product_id"));
                ps = con.prepareStatement("SELECT * FROM product_master WHERE product_id=?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                PrintWriter out = response.getWriter();
                if (rs.next()) {
                    out.println("Name: " + rs.getString("product_name") + "<br>");
                    out.println("Price: " + rs.getDouble("price") + "<br>");
                    out.println("Unit: " + rs.getString("unit") + "<br>");
                    out.println("Discount: " + rs.getInt("discount") + "<br>");
                    out.println("Stock: " + rs.getInt("stock") + "<br>");
                    out.println("Category ID: " + rs.getInt("category_id") + "<br>");
                    out.println("<img src='uploads/" + rs.getString("image") + "' width='100'>");
                } else {
                    out.println("Product not found");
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
