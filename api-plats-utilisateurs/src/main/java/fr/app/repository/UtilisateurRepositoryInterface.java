package fr.app.repository;

import java.util.ArrayList;
import fr.app.model.Utilisateur;

/**
 * Interface d'accès aux données des utilisateurs.
 */
public interface UtilisateurRepositoryInterface {

    /**
     * Méthode fermant la connexion à la base de données.
     */
    public void close();

    /**
     * Méthode retournant l'utilisateur dont l'id est passé en paramètre.
     * @param id Identifiant de l'utilisateur recherché.
     * @return un objet Utilisateur.
     */
    public Utilisateur getUtilisateur(int id);

    /**
     * Méthode retournant la liste de tous les utilisateurs.
     * @return une liste d'objets Utilisateur.
     */
    public ArrayList<Utilisateur> getAllUtilisateurs();

    /**
     * Méthode permettant de créer un nouvel utilisateur.
     * @param utilisateur L'objet Utilisateur à créer.
     * @return true si la création a réussi, false sinon.
     */
    public boolean createUtilisateur(Utilisateur utilisateur);

    /**
     * Méthode permettant de supprimer un utilisateur existant.
     * @param id Identifiant de l'utilisateur à supprimer.
     * @return true si la suppression a réussi, false sinon.
     */
    public boolean deleteUtilisateur(int id);

    /**
     * Méthode permettant de mettre à jour un utilisateur.
     * @param id Identifiant de l'utilisateur à mettre à jour.
     * @param nom Nouveau nom.
     * @param prenom Nouveau prénom.
     * @param email Nouvel email.
     * @param adresse Nouvelle adresse.
     * @return true si la mise à jour a réussi, false sinon.
     */
    public boolean updateUtilisateur(int id, String nom, String prenom, String email, String adresse);
}