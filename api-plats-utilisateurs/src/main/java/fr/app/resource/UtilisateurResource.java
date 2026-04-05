package fr.app.resource;

import fr.app.model.Utilisateur;
import fr.app.repository.UtilisateurRepositoryInterface;
import fr.app.service.UtilisateurService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

/**
 * Ressource associée aux utilisateurs.
 * (point d'accès de l'API REST).
 */
@Path("/utilisateurs")
public class UtilisateurResource {

    /**
     * Service utilisé pour acccéder aux données des utilisateurs et récupérer/modifier leurs informations.
     */
    protected UtilisateurService service;

    /**
     * Constructeur par défaut.
     */
    public UtilisateurResource() {
    }
    
    /**
     * Constructeur permettant d'initialiser le service avec une interface d'accès aux données.
     * @param platRepo object impémentant l'interface d'accès aux données.
     */
    @Inject
    public UtilisateurResource(UtilisateurRepositoryInterface userRepo) {
        this.service = new UtilisateurService(userRepo);
    }

    /**
     * Constructeur permettant d'initialiser le service avec un service.
     * @param service object impémentant l'interface de service.
     */
    public UtilisateurResource(UtilisateurService service) {
        this.service = service;
    }

    /**
     * Endpoint permettant de publier tous les utilisateurs enregistrés.
     * @return La liste des utliisateur (avec leurs informations) au format JSON.
     */
    @GET
    @Produces("application/json")
    public String getAllUtilisateurs() {
        return service.getAllUtilisateursJSON();
    }

    /**
     * Endpoint permettant de récupérer un utilisateur spécifique par son ID.
     * @param id L'identifiant de l'utilisateur
     * @return Le plat au format JSON
     */
    @GET
    @Path("{id}")
    @Produces("application/json")
    public String getUtilisateur(@PathParam("id") int id) {
        String result = service.getUtilisateurJSON(id);
        if(result == null) {
            throw new NotFoundException();
        }
        return result;
    }

    /**
     * Endpoint permettant d'ajouter un nouvel utilisateur.
     * @param plat Les données de l'utilisateur à créer
     * @return Un objet Response contenant la confirmation
     */
    @POST
    @Consumes("application/json")
    public Response createUtilisateur(Utilisateur utilisateur) {
        if (!service.createUtilisateur(utilisateur)) {
            throw new InternalServerErrorException(); 
        } else {
            return Response.status(Response.Status.CREATED).build();
        }
    }

    /**
     * Endpoint permettant de supprimer un utilisateur.
     * @param id L'identifiant de l'utilisateur à supprimer
     * @return Un objet Response contenant la confirmation
     */
    @DELETE
    @Path("{id}")
    public Response deleteUtilisateur(@PathParam("id") int id) {
        if (!service.deleteUtilisateur(id)) {
            throw new NotFoundException();
        } else {
            return Response.noContent().build();
        }
    }

    /**
     * Endpoint permettant de mettre à jour un utilisateur spécifique.
     * @param id L'identifiant de l'utilisateur à modifier
     * @param utilisateur Les nouvelles données de l'utilisateur
     * @return Un message de confirmation
     */
    @PUT
    @Path("{id}")
    @Consumes("application/json")
    public Response updateUtilisateur(@PathParam("id") int id, Utilisateur utilisateur) {
        if (!service.updateUtilisateur(id, utilisateur)) {
            throw new NotFoundException();
        } else {
            return Response.ok("updated").build();
        }
    }
}