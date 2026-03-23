package servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.UserService;

@WebServlet("/listUser")
public class listUser extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final String LIST_USERS_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("utilisateurs", userService.list());
        request.getRequestDispatcher(LIST_USERS_VIEW).forward(request, response);
    }
}
