package servlet;

import ejb.MallFacade;
import entity.item;
import jakarta.ejb.EJB;
import jakarta.mail.FetchProfile;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/item")
public class MallServlet extends HttpServlet {

    @EJB
    MallFacade facade;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String name = req.getParameter("name");
        String priceStr = req.getParameter("price");

        // Validation
        if(name == null || name.isEmpty()) {
            res.getWriter().println("Name required!");
            return;
        }

        double price = Double.parseDouble(priceStr);

        item i = new item();
        i.setName(name);
        i.setPrice(price);

        facade.addItem(FetchProfile.Item.SIZE);

        res.getWriter().println("Item Added!");
    }
}