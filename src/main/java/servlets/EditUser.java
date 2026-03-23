package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import beans.Utilisateur;
import service.UserService;
import dao.UtilisateurDao; // uniquement pour le GET

@WebServlet("/EditUser")
public class EditUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Utilisateur utilisateur = UtilisateurDao.trouver(id);

        request.setAttribute("utilisateur", utilisateur);
        request.getRequestDispatcher("/WEB-INF/modifierUtilisateur.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String prenom = request.getParameter("prenom");
        String nom = request.getParameter("nom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        userService.update(id, prenom, nom, login, password);

        response.sendRedirect("listUser");
    }
}
