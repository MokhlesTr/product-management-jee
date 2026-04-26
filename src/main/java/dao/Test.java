package dao;

import java.util.List;

import entities.Produit;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IGestionProduit gestion=new GestionProduitImpl();
		//gestion.addProduct(new Produit("souris", 50, 10));
		List<Produit> liste=gestion.getAllProducts();
		for(Produit p: liste)
		System.out.println(p);
	}

}
