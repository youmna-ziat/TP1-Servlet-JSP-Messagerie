package servlet;

import dao.DAOServices;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)

            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("connexion.jsp");
            return;
        }

        java.util.List<model.Message> messages =
                DAOServices.getPublicMessages();

        request.setAttribute("messages", messages);

        request.getRequestDispatcher("accueil.jsp")
                .forward(request, response);
    }
}