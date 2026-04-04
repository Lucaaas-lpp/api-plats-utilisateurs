package fr.app.service;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.util.ArrayList;

import fr.app.model.Plat;
import fr.app.repository.PlatRepositoryInterface;

/**
 * Classe utilisé pour récupérer les informations nécessaires à la ressource.
 * (permet de dissocier ressource et mode d'accès aux données).
 */
public class PlatService {

    /**
     * Object permettant d'accéder au dépôt où sont stockées les informations sur les plats.
     */
    protected PlatRepositoryInterface platRepo;

    /**
     * Constructeur permettant d'injecter l'accès aux données.
     * @param platRepo object impémentant l'interface d'accès aux données.
     */
    public PlatService(PlatRepositoryInterface platRepo) {
        this.platRepo = platRepo;
    }

    /**
     * Méthode retournant les informations sur les plats au format JSON.
     * @return une chaîne de caractère contenant les informations au format JSON.
     */
    public String getAllPlatsJSON() {
        ArrayList<Plat> allPlats = platRepo.getAllPlats();
        String result = null;

        try(Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(allPlats);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return result;
    }

    /**
     * Méthode retournant au format JSON les informations d'un plat recherché.
     * @param id Identifiant du plat recherché.
     * @return une châine de caractère contenant les informations au format JSON.
     */
    public String getPlatJSON(int id) {
        String result = null;
        Plat myPlat = platRepo.getPlat(id);

        if(myPlat != null) {
            try(Jsonb jsonb = JsonbBuilder.create()) {
                result = jsonb.toJson(myPlat);
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        return result;
    }

    /**
     * Méthode permettant de créer un plat.
     * @param plat object du plat à créer.
     * @return true si le plat a été créé, false sinon.
     */
    public boolean createPlat(Plat plat) {
        return platRepo.createPlat(plat);
    }

    /**
     * Méthode permettant de supprimer un plat.
     * @param id Identifiant du plat à supprimer.
     * @return true si le plat existe et que la suppression a été faite, false sinon.
     */
    public boolean deletePlat(int id) {
        return platRepo.deletePlat(id);
    }

    /**
     * Méthode permettant de mettre à jours les informations d'un plat.
     * @param id Identifiant du plat à mettre à jours.
     * @param name nouveau nom du plat.
     * @param description nouvelle description du plat.
     * @param price nouveau prix du plat.
     * @return
     */
    public boolean updatePlat(int id, Plat plat) {
        return platRepo.updatePlat(id, plat.getName(), plat.getDescription(), plat.getPrice());
    }
}
