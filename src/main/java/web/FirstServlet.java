package web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.GestionProduitImpl;
import dao.IGestionProduit;
import entities.Produit;

/*
@WebServlet(urlPatterns = {
    "/", "/accueil", "/search", "/delete", "/update", "/save", "/ajout", "/edit"
})
*/
public class FirstServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IGestionProduit gestion;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        gestion = new GestionProduitImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        String mc = "";
        
        // Gestion de la page d'accueil
        if (path.equals("/accueil") || path.equals("/")) {
            List<Produit> liste = gestion.getAllProducts();
            mc = "";
            request.setAttribute("listep", liste);
            request.setAttribute("mc", mc);
            request.getRequestDispatcher("vue.jsp").forward(request, response);
        }
        
        // Gestion de la recherche
        else if (path.equals("/search")) {
            mc = request.getParameter("mc");
            if (mc == null) mc = "";
            List<Produit> liste = gestion.getProductsByMc(mc);
            request.setAttribute("listep", liste);  // ✅ AJOUTÉ : important !
            request.setAttribute("mc", mc);
            request.getRequestDispatcher("vue.jsp").forward(request, response);
        }
        
        // Gestion de la suppression
        else if (path.equals("/delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            gestion.deleteProduct(id);
            response.sendRedirect(request.getContextPath() + "/accueil");  // ✅ CORRIGÉ
            return;
        }
        
        // Gestion de l'ajout (afficher formulaire)
        else if (path.equals("/ajout")) {
            request.setAttribute("action", "Ajouter");
            request.setAttribute("produit", new Produit("", 0, 0));
            request.getRequestDispatcher("ajouter.jsp").forward(request, response);
        }
        
        // Gestion de l'édition (afficher formulaire)
        else if (path.equals("/edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Produit p = gestion.getProduct(id);
            request.setAttribute("produit", p);
            request.setAttribute("action", "Modifier");
            request.getRequestDispatcher("ajouter.jsp").forward(request, response);
        }
        
        // Gestion de la sauvegarde (ajout/modification)
        else if (path.equals("/save") && request.getMethod().equalsIgnoreCase("post")) {
            String nom = request.getParameter("nom");
            double prix = Double.parseDouble(request.getParameter("prix"));
            int quantite = Integer.parseInt(request.getParameter("quantite"));
            int id = Integer.parseInt(request.getParameter("id"));
            
            Produit p = new Produit(nom, prix, quantite);
            
            if (id == 0) {
                gestion.addProduct(p);
            } else {
                p.setId(id);
                gestion.updateProduct(p);
            }
            
            // ✅ Redirection après sauvegarde pour éviter double soumission
            response.sendRedirect(request.getContextPath() + "/accueil");
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}