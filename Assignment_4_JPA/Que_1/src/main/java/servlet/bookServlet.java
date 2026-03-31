 package servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import jms.jmsproducer;

//import jms.JMSProducer;

public class bookServlet extends HttpServlet {

    @EJB
    private jmsproducer producer;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        producer.sendMessage(id);

        res.getWriter().println("Message Sent to Queue!");
    }
}