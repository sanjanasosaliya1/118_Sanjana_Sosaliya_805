    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

/**
 *
 * @author root
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/RegisterServlet"})
public class RegisterServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      // Read form values
        String username = request.getParameter("username");
        String loginId = request.getParameter("login_id");
        String password = request.getParameter("password");
        String question = request.getParameter("password_question");
        String answer = request.getParameter("password_answer");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String pin = request.getParameter("pin");
        String captchaInput = request.getParameter("captcha_input");
        
        String dobStr = request.getParameter("dob");
        Date dob = Date.valueOf(dobStr); // converts yyyy-mm-dd to SQL Date


        // Captcha validation
//        HttpSession session = request.getSession();
//        String captchaSession = (String) session.getAttribute("captcha");
//
//        if (!captchaInput.equals(captchaSession)) {
//            response.sendRedirect("register.jsp?msg=Invalid Captcha");
//            return;
//        }

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO user_master "
                    + "(username, login_id, password, password_question, password_answer, "
                    + "email, phone, address, city, state, country, pin, dob) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";


            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, loginId);
            ps.setString(3, password);
            ps.setString(4, question);
            ps.setString(5, answer);
            ps.setString(6, email);
            ps.setString(7, phone);
            ps.setString(8, address);
            ps.setString(9, city);
            ps.setString(10, state);
            ps.setString(11, country);
            ps.setString(12, pin);
            ps.setDate(13, dob);

            ps.executeUpdate();

            response.sendRedirect("Pages/login.jsp?msg=Registration Successful");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Pages/register.jsp?msg=Error");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
