package servlets.admin;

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

@WebServlet(urlPatterns = { "/admin/accueil", "/admin/liste", "/admin/save", "/admin/delete", "/admin/edit", "/admin/ajout" })
public class ProduitAdminServlet extends HttpServlet {
    private IGestionProduit gestion;

    @Override
    public void init() throws ServletException {
        gestion = new GestionProduitImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");

        // Contrôle d'accès
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getServletPath();

        if (path.equals("/admin/accueil")) {
            request.setAttribute("nbProduits", gestion.getNbProduits());
            request.setAttribute("valeurStock", gestion.getValeurTotaleStock());
            request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
        } else if (path.equals("/admin/liste")) {
            String mc = request.getParameter("mc");
            if (mc == null) mc = "";
            List<Produit> products = gestion.getProductsByMc(mc);
            request.setAttribute("listep", products);
            request.setAttribute("mc", mc);
            request.getRequestDispatcher("/admin/liste_produits.jsp").forward(request, response);
        } else if (path.equals("/admin/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            gestion.deleteProduct(id);
            response.sendRedirect("liste");
        } else if (path.equals("/admin/ajout")) {
            request.setAttribute("produit", new Produit());
            request.setAttribute("mode", "ajout");
            request.getRequestDispatcher("/admin/form_produit.jsp").forward(request, response);
        } else if (path.equals("/admin/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Produit p = gestion.getProduct(id);
            request.setAttribute("produit", p);
            request.setAttribute("mode", "edit");
            request.getRequestDispatcher("/admin/form_produit.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getServletPath();
        if (path.equals("/admin/save")) {
            String idStr = request.getParameter("id");
            String nom = request.getParameter("nom");
            double prix = Double.parseDouble(request.getParameter("prix"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));

            Produit p = new Produit(nom, prix, quantite);
            if (idStr != null && !idStr.isEmpty()) {
                p.setId(Integer.parseInt(idStr));
                gestion.updateProduct(p);
            } else {
                gestion.addProduct(p);
            }
            response.sendRedirect("liste");
        }
    }
}
