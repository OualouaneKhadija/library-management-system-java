package ma.est.gestion_bibliotheque.model;

import java.time.LocalDateTime;

/**
 * Classe représentant un adhérent de la bibliothèque
 */
public class Adherent {
    private Integer numAdherent;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private int nbEmpruntsActifs;
    private boolean bloque;
    private LocalDateTime dateInscription;

    public static final int MAX_EMPRUNTS = 3;

    public Adherent() {
        this.nbEmpruntsActifs = 0;
        this.bloque = false;
        this.dateInscription = LocalDateTime.now();
    }

    public Adherent(String nom, String prenom, String email, String telephone) {
        this();
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
    }

    public Adherent(Integer numAdherent, String nom, String prenom, String email, 
                    String telephone, int nbEmpruntsActifs, boolean bloque, 
                    LocalDateTime dateInscription) {
        this.numAdherent = numAdherent;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.nbEmpruntsActifs = nbEmpruntsActifs;
        this.bloque = bloque;
        this.dateInscription = dateInscription;
    }

    // Getters et Setters
    public Integer getNumAdherent() {
        return numAdherent;
    }

    public void setNumAdherent(Integer numAdherent) {
        this.numAdherent = numAdherent;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getNbEmpruntsActifs() {
        return nbEmpruntsActifs;
    }

    public void setNbEmpruntsActifs(int nbEmpruntsActifs) {
        this.nbEmpruntsActifs = nbEmpruntsActifs;
    }

    public boolean isBloque() {
        return bloque;
    }

    public void setBloque(boolean bloque) {
        this.bloque = bloque;
    }

    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDateTime dateInscription) {
        this.dateInscription = dateInscription;
    }

    // Méthodes utilitaires
    public boolean peutEmprunter() {
        return !bloque && nbEmpruntsActifs < MAX_EMPRUNTS;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public boolean peutEtreSupprime() {
        return nbEmpruntsActifs == 0;
    }

    @Override
    public String toString() {
        return "Adherent{" +
                "numAdherent=" + numAdherent +
                ", nomComplet='" + getNomComplet() + '\'' +
                ", email='" + email + '\'' +
                ", empruntsActifs=" + nbEmpruntsActifs +
                ", bloque=" + bloque +
                '}';
    }
}
