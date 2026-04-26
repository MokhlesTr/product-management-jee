package servlets.client;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.GestionProduitImpl;
import dao.IGestionProduit;
import entities.Produit;
import entities.Utilisateur;

@WebServlet("/client/catalogue")
public class CatalogueServlet extends HttpServlet {
    private IGestionProduit gestion;

    @Override
    public void init() throws ServletException {
        gestion = new GestionProduitImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");

        if (user == null || !"USER".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String mc = request.getParameter("mc");
        if (mc == null) mc = "";
        List<Produit> products = gestion.getProductsByMc(mc);
        request.setAttribute("produits", products);
        request.setAttribute("mc", mc);
        request.getRequestDispatcher("/client/catalogue.jsp").forward(request, response);
    }
}
