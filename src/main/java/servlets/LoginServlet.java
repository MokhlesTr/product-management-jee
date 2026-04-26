package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.IUtilisateurDAO;
import dao.UtilisateurDAOImpl;
import entities.Utilisateur;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private IUtilisateurDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new UtilisateurDAOImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String pass = request.getParameter("password");
        
        Utilisateur user = dao.checkLogin(login, pass);
        
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", user);
            
            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect("admin/accueil");
            } else {
                response.sendRedirect("client/catalogue");
            }
        } else {
            request.setAttribute("error", "Login ou mot de passe incorrect");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
