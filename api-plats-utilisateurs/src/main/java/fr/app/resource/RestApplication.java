package fr.app.resource;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.io.InputStream;
import java.util.Properties;

import fr.app.repository.PlatRepositoryInterface;
import fr.app.repository.PlatRepositoryMariadb;
import fr.app.repository.UtilisateurRepositoryInterface;
import fr.app.repository.UtilisateurRepositoryMariadb;

/**
 * Configure le chemin de base pour toutes les ressources REST.
 */
@ApplicationPath("/api")
@ApplicationScoped
public class RestApplication extends Application {

    @Produces
    private PlatRepositoryInterface openDbConnection(){
        PlatRepositoryMariadb db = null;
        Properties props = new Properties();

        try {
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            if (input == null) {
                System.err.println("Désolé, impossible de trouver db.properties");
                return null;
            }
            props.load(input);

            db = new PlatRepositoryMariadb(
                props.getProperty("db.url"), 
                props.getProperty("db.user"), 
                props.getProperty("db.password")
            );
            
        } catch (Exception e){
            System.err.println("Erreur de connexion : " + e.getMessage());
        }
        
        return db;
    }

    @Produces
    private UtilisateurRepositoryInterface openUserDbConnection(){
        UtilisateurRepositoryMariadb db = null;
        Properties props = new Properties();

        try {
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            if (input != null) {
                props.load(input);
                db = new UtilisateurRepositoryMariadb(
                    props.getProperty("db.url"), 
                    props.getProperty("db.user"), 
                    props.getProperty("db.password")
                );
            }
        } catch (Exception e){
            System.err.println("Erreur de connexion Utilisateurs : " + e.getMessage());
        }
        return db;
    }

    private void closeUserDbConnection(@Disposes UtilisateurRepositoryInterface userRepo ) {
        if(userRepo != null) userRepo.close();
    }

    /**
     * Méthode permettant de fermer la connexion à la base de données lorsque l'application est arrêtée
     * @param platRepo la connexion à la base de données instanciée dans la méthode @openDbConnection
     */
    private void closeDbConnection(@Disposes PlatRepositoryInterface platRepo ) {
        platRepo.close();
    }
}