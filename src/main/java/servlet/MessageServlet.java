package servlet;

import dao.DAOServices;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/message")
public class MessageServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String sujet = request.getParameter("sujet");
        String contenu = request.getParameter("contenu");

        // TEMPORAIRE → on met idPersonne = 2
        int idPersonne = 2;

        DAOServices.addMessage(idPersonne, sujet, contenu);

        response.sendRedirect("accueil");
    }
}
