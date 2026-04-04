package fr.app.model;

/**
 * Classe représentant un utilisateur.
 */
public class Utilisateur {

    /** Id de l'utilsateur */
    protected int id;

    /** Nom de l'utilisateur */
    protected String nom;

    /** Prénom de l'utilisateur */
    protected String prenom;

    /** Email de l'utilisateur */
    protected String email;

    /** Adresse de l'utilisateur */
    protected String adresse;

    /**
     * Constructeur par défaut.
     */
    public Utilisateur() {
    }

    /**
     * Constructeur de l'utilisateur.
     * @param id Id de l'utilisateur.
     * @param nom Nom de l'utilisateur.
     * @param prenom Prénom de l'utilisateur
     * @param email Email de l'utilisateur.
     * @param adresse Adresse de l'utilisateur.
     */
    public Utilisateur(int id, String nom, String prenom, String email, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.adresse = adresse;
    }

    /**
     * Méthode permettant de récupérer l'id d'un utilisateur.
     * @return Id de l'utilisateur.
     */
    public int getId() {
        return id;
    
    }

    /**
     * Méthode permettant de récupérer le nom d'un utilisateur.
     * @return Nom de l'utilisateur.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Méthode permettant de récupérer le prénom d'un utilisateur.
     * @return Prénom de l'utilisateur.
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Méthode permettant de récupérer l'email d'un utilisateur.
     * @return Email de l'utilisateur.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Méthode permettant de récupérer l'adresse d'un utilisateur.
     * @return Adresse de l'utilisateur.
     */
    public String getAdresse() {
        return adresse;
    }

    /**
     * Méthode permettant de modifier l'id d'un utilisateur.
     * @param id Id de l'utilisateur.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Méthode permettant de modifier le nom d'un utlisateur.
     * @param nom Nom de l"utilisateur.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Méthode permettant de modifier le prénom d'un utilisateur.
     * @param prenom Prénom de l'utilisateur.
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Méthode permettant de modifier l'email d'un utilisateur.
     * @param email Email de l'utilisateur.
     */
    public void setEmail(String email) {
        this.email = email; 
    }

    /**
     * Méthode permettant de modifier l'adressse d'un utilisateur.
     * @param adresse Adresse de l'utilisateur.
     */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    
    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", adresse='" + adresse + '\'' +
                '}';
    }
}