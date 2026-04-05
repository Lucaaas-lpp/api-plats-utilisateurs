package fr.app.model;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * Classe représentant un plat.
 */
public class Plat {

    /** Id du plat */
    protected int id;

    /** Nom du plat */
    @JsonbProperty("nom")
    protected String name;

    /** Description du plat */
    protected String description;

    /** Prix du plat */
    @JsonbProperty("prix")
    protected float price;

    /**
     * Constructeur par défaut.
     */
    public Plat() {
    }

    /**
     * Constructeur de Plat.
     * @param id Id du plat.
     * @param name Nom du plat.
     * @param description Description du plat.
     * @param price Prix du plat.
     */
    public Plat(int id, String name, String description, float price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    /**
     * Méthode permettant de récupérer l'id d'un plat.
     * @return Id du plat.
     */
    public int getId() {
        return id;
    }

    /**
     * Méthode permettant de récupérer le nom d'un plat.
     * @return Nom du plat.
     */
    public String getName() {
        return name;
    }

    /**
     * Méthode permettant de récupérer la description d'un plat.
     * @return Description du plat.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Méthode permettant de récupérer le prix d'un plat.
     * @return Prix du plat.
     */
    public float getPrice() {
        return price;
    }

    /**
     * Méthode permettant de modifier l'id d'un plat.
     * @param id Id du plat.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Méthode permettant de modifier le nom d'un plat.
     * @param name Nom du plat.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Méthode permettant de modifier la description d'un plat.
     * @param description Description du plat.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Méthode permettant de modifier le prix d'un plat.
     * @param price Prix du plat.
     */
    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString(){
        return "Plat{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                '}';
    }
}