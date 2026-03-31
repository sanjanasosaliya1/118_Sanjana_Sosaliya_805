package client;

import ejb.cartbean;
import ejb.productbean;
import entity.product;
import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/cart")
public class cartservlet extends HttpServlet {

    @EJB
    cartbean cart;

    @EJB
    productbean productBean;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        product p = productBean.find(id);
        cart.addToCart(p);

        res.getWriter().println("Total: " + cart.getTotal());
    }
}