package fr.app.service;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.util.ArrayList;

import fr.app.model.Utilisateur;
import fr.app.repository.UtilisateurRepositoryInterface;

/**
 * Classe utilisé pour récupérer les informations nécessaires à la ressource.
 * (permet de dissocier ressource et mode d'accès aux données).
 */
public class UtilisateurService {

    /**
     * Object permettant d'accéder au dépôt où sont stockées les informations sur les utilisateurs.
     */
    protected UtilisateurRepositoryInterface userRepo;

    /**
     * Constructeur permettant d'injecter l'accès aux données.
     * @param platRepo object impémentant l'interface d'accès aux données.
     */
    public UtilisateurService(UtilisateurRepositoryInterface userRepo) {
        this.userRepo = userRepo;
    }

    /**
     * Méthode retournant les informations sur les utilisateurs au format JSON.
     * @return une chaîne de caractère contenant les informations au format JSON.
     */
    public String getAllUtilisateursJSON() {
        ArrayList<Utilisateur> allUsers = userRepo.getAllUtilisateurs();
        String result = null;
        try(Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(allUsers);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return result;
    }

    /**
     * Méthode retournant au format JSON les informations d'un utilisateur recherché.
     * @param id Identifiant de l'utilsateur recherché.
     * @return une châine de caractère contenant les informations au format JSON.
     */
    public String getUtilisateurJSON(int id) {
        String result = null;
        Utilisateur myUser = userRepo.getUtilisateur(id);
        if(myUser != null) {
            try(Jsonb jsonb = JsonbBuilder.create()) {
                result = jsonb.toJson(myUser);
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        return result;
    }

    /**
     * Méthode permettant de créer un utilisateur.
     * @param utilisateur object de l'utilisateur à créer.
     * @return true si l'utilsateur a été créé, false sinon.
     */
    public boolean createUtilisateur(Utilisateur utilisateur) {
        return userRepo.createUtilisateur(utilisateur);
    }

    /**
     * Méthode permettant de supprimer un utilisateur.
     * @param id Identifiant de l'utilisateur à supprimer.
     * @return true si l'utilisateur existe et que la suppression a été faite, false sinon.
     */
    public boolean deleteUtilisateur(int id) {
        return userRepo.deleteUtilisateur(id);
    }

    /**
     * Méthode permettant de mettre à jours les informations d'un utilisateur.
     * @param id Identifiant de l'utilisateur à mettre à jours.
     * @param nom nouveau nom de l'utilisateur.
     * @param prenom nouveau pénom de l'utilisateur
     * @param email nouvelle email de l'utilisateur.
     * @param adresse nouvelle adresse de l'utilisateur.
     * @return
     */
    public boolean updateUtilisateur(int id, Utilisateur utilisateur) {
        return userRepo.updateUtilisateur(id, utilisateur.getNom(), utilisateur.getPrenom(), utilisateur.getEmail(), utilisateur.getAdresse());
    }
}