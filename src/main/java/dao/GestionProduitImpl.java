package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entities.Produit;

public class GestionProduitImpl implements IGestionProduit {

	private Connection cnx=SingletonConnection.getInstance();
	
	@Override
	public void addProduct(Produit p) {
		try {
		PreparedStatement ps=cnx.prepareStatement("insert into produit(nom, prix,quantite) values(?, ?, ?)");
		ps.setString(1,p.getNom());
		ps.setDouble(2, p.getPrix());
		ps.setInt(3, p.getQuantite());
		ps.executeUpdate();
		} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		// TODO Auto-generated method stub
		}
		
	}

	@Override
	public List<Produit> getAllProducts() {
	List<Produit> resultat=new ArrayList<Produit>();

	try {
	PreparedStatement ps=cnx.prepareStatement("select * from produit");
	ResultSet rs=ps.executeQuery();
	while(rs.next())
		{
			int id=rs.getInt(1);
			String nom=rs.getString(2);
			double prix=rs.getDouble(3);
			int quantite= rs.getInt(4);
			resultat.add(new Produit(id, nom, prix, quantite));
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		// TODO Auto-generated method stub
		return resultat;
	}
	

	@Override
	public List<Produit> getProductsByMc(String mc) {
		List<Produit> resultat=new ArrayList<Produit>();

		try {
		PreparedStatement ps=cnx.prepareStatement("select * from produit where nom like ?");
		ps.setString(1,"%"+mc+"%");
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			int id=rs.getInt(1);
			String nom=rs.getString(2);
			double prix=rs.getDouble(3);
			int quantite= rs.getInt(4);
			resultat.add(new Produit(id, nom, prix, quantite));
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return resultat;
	}
	
	@Override
	public Produit getProduct(int id) {
		Produit p=null;

		try {
		PreparedStatement ps=cnx.prepareStatement("select * from produit where id = ?");
		ps.setInt(1,id);
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			String nom=rs.getString(2);
			double prix=rs.getDouble(3);
			int quantite=rs.getInt(4);
			p=new Produit(id, nom, prix, quantite);
		}

		} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return p;
	}

	@Override
	public void deleteProduct(int id) {
		try {
			PreparedStatement ps=cnx.prepareStatement("delete from produit where id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			}
	}

	@Override
	public void updateProduct(Produit p) {
		try {
			PreparedStatement ps=cnx.prepareStatement("update produit set nom =? ,prix =? , quantite =? where id =? ");
			ps.setString(1,p.getNom());
			ps.setDouble(2, p.getPrix());
			ps.setInt(3, p.getQuantite());
			ps.setInt(4, p.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}
	}

	@Override
	public int getNbProduits() {
		int nb = 0;
		try {
			PreparedStatement ps = cnx.prepareStatement("SELECT COUNT(*) FROM produit");
			ResultSet rs = ps.executeQuery();
			if (rs.next()) nb = rs.getInt(1);
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return nb;
	}

	@Override
	public double getValeurTotaleStock() {
		double total = 0;
		try {
			PreparedStatement ps = cnx.prepareStatement("SELECT SUM(prix * quantite) FROM produit");
			ResultSet rs = ps.executeQuery();
			if (rs.next()) total = rs.getDouble(1);
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return total;
	}
}
