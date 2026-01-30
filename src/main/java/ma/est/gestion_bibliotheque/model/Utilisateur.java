package ma.est.gestion_bibliotheque.model;

import ma.est.gestion_bibliotheque.model.enums.Role;
import java.time.LocalDateTime;

/**
 * Classe représentant un compte utilisateur du système
 */
public class Utilisateur {
    private Integer id;
    private String login;
    private String password;
    private Role role;
    private boolean actif;
    private LocalDateTime dateCreation;

    public Utilisateur() {
        this.actif = true;
        this.dateCreation = LocalDateTime.now();
    }

    public Utilisateur(String login, String password, Role role) {
        this();
        this.login = login;
        this.password = password;
        this.role = role;
    }

    public Utilisateur(Integer id, String login, String password, Role role, 
                       boolean actif, LocalDateTime dateCreation) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.role = role;
        this.actif = actif;
        this.dateCreation = dateCreation;
    }

    // Getters et Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public boolean isAdmin() {
        return this.role == Role.ADMIN;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", role=" + role +
                ", actif=" + actif +
                '}';
    }
}