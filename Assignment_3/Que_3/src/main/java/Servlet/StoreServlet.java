/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import EJB.StoreBeanLocal;
import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author root
 */
@WebServlet(name = "StoreServlet", urlPatterns = {"/StoreServlet"})
public class StoreServlet extends HttpServlet {
    
    @EJB StoreBeanLocal ejb;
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
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet StoreServlet</title>");
            out.println("</head>");
            out.println("<body>");
            
        String action = request.getParameter("action");

          if(action == null){
              response.sendRedirect("JSP/AddProduct.jsp");
              return;
          }

          // ADD CATEGORY
          if(action.equals("addCategory")) {
              ejb.addCategory(request.getParameter("categoryName"));
              response.sendRedirect("JSP/AddCategory.jsp");
          }

          // ADD PRODUCT
          else if(action.equals("addProduct")) {
              ejb.addProduct(
                  request.getParameter("productName"),
                  Double.parseDouble(request.getParameter("price")),
                  Integer.parseInt(request.getParameter("stock")),
                  Integer.parseInt(request.getParameter("categoryId"))
              );
              response.sendRedirect("StoreServlet?action=list");
          }

          // LIST PRODUCTS
          else if(action.equals("list")) {
              request.setAttribute("products", ejb.getAllProducts());
              request.getRequestDispatcher("JSP/DisplayProducts.jsp")
                     .forward(request, response);
          }

          // DELETE PRODUCT
          else if(action.equals("delete")) {
              int id = Integer.parseInt(request.getParameter("id"));
              ejb.deleteProduct(id);
              response.sendRedirect("StoreServlet?action=list");
          }

          // OPEN UPDATE PAGE
          else if(action.equals("edit")) {
              request.getRequestDispatcher("JSP/UpdateProduct.jsp")
                     .forward(request, response);
          }

          // UPDATE PRODUCT
          else if(action.equals("updateProduct")) {
              ejb.updateProduct(
                  Integer.parseInt(request.getParameter("id")),
                  request.getParameter("productName"),
                  Double.parseDouble(request.getParameter("price")),
                  Integer.parseInt(request.getParameter("stock")),
                  Integer.parseInt(request.getParameter("categoryId"))
              );
              response.sendRedirect("StoreServlet?action=list");
          }

            //response.sendRedirect(request.getContextPath() + "/JSP/AddProduct.jsp");
            out.println("</body>");
            out.println("</html>");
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
