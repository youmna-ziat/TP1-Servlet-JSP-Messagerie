package servlet;

import dao.DAOServices;
import model.Message;
import model.Personne;
import util.HashUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/connexion")
public class ConnexionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String motDePasse = request.getParameter("motDePasse");

        String motDePasseHache = HashUtil.hashPassword(motDePasse);

        Personne user =
                DAOServices.authenticateUser(nom, prenom, motDePasseHache);

        if (user != null) {

            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            List<Message> messages =
                    DAOServices.getUserMessages(user.getIdPersonne());

            request.setAttribute("messages", messages);

            request.getRequestDispatcher("compte.jsp")
                    .forward(request, response);

        } else {

            response.getWriter().println(
                    "Nom ou mot de passe incorrect !");
        }
    }
}