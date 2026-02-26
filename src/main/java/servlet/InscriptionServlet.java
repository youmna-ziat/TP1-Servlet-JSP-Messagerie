package servlet;

import dao.DAOServices;
import util.HashUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/inscription")
public class InscriptionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String motDePasse = request.getParameter("motDePasse");

        // Hachage du mot de passe
        String motDePasseHache = HashUtil.hashPassword(motDePasse);

        boolean succes = DAOServices.registerUser(nom, prenom, motDePasseHache);

        if (succes) {
            response.sendRedirect("accueil");
        } else {
            response.getWriter().println("Erreur lors de l'inscription.");
        }
    }
}