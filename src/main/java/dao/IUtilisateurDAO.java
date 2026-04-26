package dao;

import entities.Utilisateur;

public interface IUtilisateurDAO {
    /**
     * Vérifie les credentials de l'utilisateur.
     * @param login
     * @param password
     * @return L'utilisateur s'il existe et si le mot de passe est correct, sinon null.
     */
    public Utilisateur checkLogin(String login, String password);
}
