package entities;

import java.io.Serializable;

/**
 * Entité LignePanier pour la gestion du panier en session.
 * @author Antigravity
 */
public class LignePanier implements Serializable {
    private Produit produit;
    private int quantite;
    private double sousTotal;

    public LignePanier() {
        super();
    }

    public LignePanier(Produit produit, int quantite) {
        this.produit = produit;
        this.quantite = quantite;
        this.sousTotal = produit.getPrix() * quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
        this.sousTotal = this.produit.getPrix() * quantite;
    }

    public double getSousTotal() {
        return sousTotal;
    }

    public void setSousTotal(double sousTotal) {
        this.sousTotal = sousTotal;
    }
}
