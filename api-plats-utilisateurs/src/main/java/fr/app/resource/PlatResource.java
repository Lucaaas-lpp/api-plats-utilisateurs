package fr.app.resource;

import fr.app.model.Plat;
import fr.app.repository.PlatRepositoryInterface;
import fr.app.service.PlatService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

/**
 * Ressource associée aux plats.
 * (point d'accès de l'API REST).
 */
@Path("/plats")
public class PlatResource {

    /**
     * Service utilisé pour acccéder aux données des plats et récupérer/modifier leurs informations.
     */
    protected PlatService service;

    /**
     * Constructeur par défaut.
     */
    public PlatResource() {
    }
    
    /**
     * Constructeur permettant d'initialiser le service avec une interface d'accès aux données.
     * @param platRepo object impémentant l'interface d'accès aux données.
     */
    @Inject
    public PlatResource(PlatRepositoryInterface platRepo) {
        this.service = new PlatService(platRepo);
    }

    /**
     * Constructeur permettant d'initialiser le service avec un service.
     * @param service object impémentant l'interface de service.
     */
    public PlatResource(PlatService service) {
        this.service = service;
    }

    /**
     * Endpoint permettant de publier tous les plats enregistrés.
     * @return La liste des plats (avec leurs informations) au format JSON.
     */
    @GET
    @Produces("application/json")
    public String getAllPlats() {
        return service.getAllPlatsJSON();
    }

    /**
     * Endpoint permettant de récupérer un plat spécifique par son ID.
     * @param id L'identifiant du plat
     * @return Le plat au format JSON
     */
    @GET
    @Path("{id}")
    @Produces("application/json")
    public String getPlat(@PathParam("id") int id) {
        String result = service.getPlatJSON(id);

        if(result == null) {
            throw new NotFoundException();
        }

        return service.getPlatJSON(id);
    }

    /**
     * Endpoint permettant d'ajouter un nouveau plat.
     * @param plat Les données du plat à créer
     * @return Un objet Response contenant la confirmation
     */
    @POST
    @Consumes("application/json")
    public Response createPlat(Plat plat) {
        if (!service.createPlat(plat)) {
            throw new InternalServerErrorException(); 
        } else {
            return Response.ok("created").build();
        }
    }

    /**
     * Endpoint permettant de supprimer un plat.
     * @param id L'identifiant du plat à supprimer
     * @return Un objet Response contenant la confirmation
     */
    @DELETE
    @Path("{id}")
    public Response deletePlat(@PathParam("id") int id) {
        if (!service.deletePlat(id)) {
            throw new NotFoundException();
        } else {
            return Response.ok("deleted").build();
        }
    }

    /**
     * Endpoint permettant de mettre à jour un plat spécifique.
     * @param id L'identifiant du plat à modifier
     * @param plat Les nouvelles données du plat
     * @return Un message de confirmation
     */
    @PUT
    @Path("{id}")
    @Consumes("application/json")
    public Response updatePlat(@PathParam("id") int id, Plat plat) {
        if (!service.updatePlat(id, plat)) {
            throw new NotFoundException();
        } else {
            return Response.ok("updated").build();
        }
    }

}
