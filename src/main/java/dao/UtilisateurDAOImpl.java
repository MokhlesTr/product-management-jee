package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import entities.Utilisateur;

public class UtilisateurDAOImpl implements IUtilisateurDAO {

    @Override
    public Utilisateur checkLogin(String login, String password) {
        Connection conn = SingletonConnection.getInstance();
        Utilisateur user = null;
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM utilisateur WHERE login = ? AND mot_de_passe = ?");
            ps.setString(1, login);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new Utilisateur();
                user.setId(rs.getLong("id"));
                user.setLogin(rs.getString("login"));
                user.setMotDePasse(rs.getString("mot_de_passe"));
                user.setRole(rs.getString("role"));
            }
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
}
