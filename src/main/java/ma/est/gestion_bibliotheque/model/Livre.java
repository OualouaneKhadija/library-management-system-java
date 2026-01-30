package ma.est.gestion_bibliotheque.model;

import java.time.LocalDateTime;

/**
 * Classe représentant un livre dans le catalogue
 */
public class Livre {
    private String isbn;
    private String titre;
    private String auteur;
    private Integer categorieId;
    private Categorie categorie;
    private int nbExemplaires;
    private int nbDisponibles;
    private LocalDateTime dateAjout;

    public Livre() {
        this.dateAjout = LocalDateTime.now();
        this.nbExemplaires = 1;
        this.nbDisponibles = 1;
    }

    public Livre(String isbn, String titre, String auteur, Integer categorieId, int nbExemplaires) {
        this();
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.categorieId = categorieId;
        this.nbExemplaires = nbExemplaires;
        this.nbDisponibles = nbExemplaires;
    }

    public Livre(String isbn, String titre, String auteur, Integer categorieId, 
                 int nbExemplaires, int nbDisponibles, LocalDateTime dateAjout) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.categorieId = categorieId;
        this.nbExemplaires = nbExemplaires;
        this.nbDisponibles = nbDisponibles;
        this.dateAjout = dateAjout;
    }

    // Getters et Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Integer getCategorieId() {
        return categorieId;
    }

    public void setCategorieId(Integer categorieId) {
        this.categorieId = categorieId;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
        if (categorie != null) {
            this.categorieId = categorie.getId();
        }
    }

    public int getNbExemplaires() {
        return nbExemplaires;
    }

    public void setNbExemplaires(int nbExemplaires) {
        this.nbExemplaires = nbExemplaires;
    }

    public int getNbDisponibles() {
        return nbDisponibles;
    }

    public void setNbDisponibles(int nbDisponibles) {
        this.nbDisponibles = nbDisponibles;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(LocalDateTime dateAjout) {
        this.dateAjout = dateAjout;
    }

    // Méthodes utilitaires
    public boolean isDisponible() {
        return nbDisponibles > 0;
    }

    public boolean peutEtreSupprime() {
        return nbDisponibles == nbExemplaires;
    }

    public int getNbEmpruntes() {
        return nbExemplaires - nbDisponibles;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "isbn='" + isbn + '\'' +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", disponibles=" + nbDisponibles + "/" + nbExemplaires +
                '}';
    }
}