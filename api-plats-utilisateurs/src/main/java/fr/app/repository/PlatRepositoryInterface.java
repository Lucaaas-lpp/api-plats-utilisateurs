package fr.app.repository;

import java.util.*;

import fr.app.model.Plat;

/**
 * Interface d'accès aux données des plats.
 */
public interface PlatRepositoryInterface {

    /**
     * Méthode fermant le dépôt où sont stockées les informations sur les plats.
     */
    public void close();

    /**
     * Méthode retournant Le plat dont l'id est passée en paramètre.
     * @param id Identifiant du Plat recherché.
     * @return un object Plat représentant le plat recherché.
     */
    public Plat getPlat(int id);

    /**
     * Méthode retourant la liste des plats.
     * @return une liste d'objects Plats.
     */
    public ArrayList<Plat> getAllPlats();

    /**
     * Méthode permettant de créer un nouveau plat.
     * @param plat Object du plat créer.
     * @return true si le plat à été créer, false sinon.
     */
    public boolean createPlat(Plat plat);

    /**
     * Méthode permettant de supprimer un plat existant.
     * @param id Identifiant du plat à supprimer
     * @return true si la plat existe et que la suppression à été faite, false sinon.
     */
    public boolean deletePlat(int id);

    /**
     * Méthode permettant de mettre à jours un plat enregistré.
     * 
     * @param id Identifiant du plat à mettre à jours.
     * @param name nouveau nom du plat.
     * @param description nouvelle description du plat.
     * @param price nouveau prix du plat.
     * @return true si le plat existe et la mise à jours a été faite, false sinon.
     */
    public boolean updatePlat(int id, String name, String description, float price);
}