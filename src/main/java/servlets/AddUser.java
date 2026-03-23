package servlets;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import forms.AddUserForm;
import service.UserService;
import beans.Utilisateur;


@WebServlet("/addUser")
public class AddUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String ADD_USERS_VIEW = "/WEB-INF/ajouterUtilisateur.jsp";

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("form", new AddUserForm());
        getServletContext().getRequestDispatcher(ADD_USERS_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AddUserForm form = new AddUserForm();
        Utilisateur utilisateur = form.validate(request);

        request.setAttribute("form", form);

        if (form.hasErrors()) {
            getServletContext().getRequestDispatcher(ADD_USERS_VIEW).forward(request, response);
        } else {
            userService.add(utilisateur.getNom(), utilisateur.getPrenom(), 
                            utilisateur.getLogin(), utilisateur.getPassword());

            response.sendRedirect("listUser");
        }
    }
}
