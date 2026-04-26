package dao;


import java.util.List;

import entities.Produit;

public interface IGestionProduit {
	
	public void addProduct(Produit p);
	
	public List<Produit> getAllProducts();
	public List<Produit> getProductsByMc(String mc);
	public Produit getProduct(int id);
	public void deleteProduct(int id);
	public void updateProduct(Produit p);
	
	// Statistiques pour le Dashboard
	public int getNbProduits();
	public double getValeurTotaleStock();
}
