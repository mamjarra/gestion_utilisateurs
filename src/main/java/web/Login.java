package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import beans.Utilisateur;
import dao.UtilisateurDao;

@WebServlet("/login")

public class Login extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // affiche la page de connexion
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String log = request.getParameter("login");
        String pass = request.getParameter("password");

        // appel de la methode d'authentification du DAO
        Utilisateur user = UtilisateurDao.authentifier(log, pass);

        if (user != null) {
            // connexion reussie : on cree la session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("list"); // redirige vers la liste des utilisateurs
        } else {
            // echec : on retourne au login avec un message d'erreur
            request.setAttribute("error", "Login ou mot de passe incorrect");
            request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
        }
    }

}
