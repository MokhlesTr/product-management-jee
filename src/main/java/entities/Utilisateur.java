package entities;

import java.io.Serializable;

/**
 * Entité Utilisateur pour la gestion de l'authentification et des rôles.
 * @author Antigravity
 */
public class Utilisateur implements Serializable {
    private Long id;
    private String login;
    private String motDePasse;
    private String role; // "ADMIN" ou "USER"

    public Utilisateur() {
        super();
    }

    public Utilisateur(String login, String motDePasse, String role) {
        this.login = login;
        this.motDePasse = motDePasse;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Utilisateur [id=" + id + ", login=" + login + ", role=" + role + "]";
    }
}
