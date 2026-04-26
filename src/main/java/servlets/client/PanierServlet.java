package servlets.client;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.GestionProduitImpl;
import dao.IGestionProduit;
import entities.LignePanier;
import entities.Produit;
import entities.Utilisateur;

@WebServlet(urlPatterns = { "/client/panier", "/client/ajouterPanier", "/client/viderPanier" })
public class PanierServlet extends HttpServlet {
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

        String path = request.getServletPath();

        if (path.equals("/client/panier")) {
            request.getRequestDispatcher("/client/panier.jsp").forward(request, response);
        } else if (path.equals("/client/ajouterPanier")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Produit p = gestion.getProduct(id);
            
            if (p != null) {
                Map<Integer, LignePanier> panier = (Map<Integer, LignePanier>) session.getAttribute("panier");
                if (panier == null) {
                    panier = new HashMap<>();
                    session.setAttribute("panier", panier);
                }
                
                if (panier.containsKey(id)) {
                    LignePanier lp = panier.get(id);
                    lp.setQuantite(lp.getQuantite() + 1);
                } else {
                    panier.put(id, new LignePanier(p, 1));
                }
            }
            response.sendRedirect("catalogue");
        } else if (path.equals("/client/viderPanier")) {
            session.removeAttribute("panier");
            response.sendRedirect("panier");
        }
    }
}
