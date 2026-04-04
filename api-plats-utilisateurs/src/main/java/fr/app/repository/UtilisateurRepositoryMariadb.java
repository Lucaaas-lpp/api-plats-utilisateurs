package fr.app.repository;

import java.io.Closeable;
import java.sql.*;
import java.util.ArrayList;
import fr.app.model.Utilisateur;

/**
 * Classe permettant d'accéder aux utilisateurs stockés dans une base de données Mariadb.
 */
public class UtilisateurRepositoryMariadb implements UtilisateurRepositoryInterface, Closeable {

    /**
     * Accès à la base de données (session).
     */
    protected Connection dbConnection;

    /**
     * Constructeur de la classe.
     * @param infoConnection chaîne de caractères avec les informations de connexion
     * @param user chaîne de caractères contenant l'identifiant de connexion à la base de données
     * @param pwd chaîne de caractères contenant le mot de passe à utiliser
     * @throws java.sql.SQLException
     * @throws java.lang.ClassNotFoundException
     */
    public UtilisateurRepositoryMariadb(String infoConnection, String user, String pwd) throws java.sql.SQLException, java.lang.ClassNotFoundException {
        Class.forName("org.mariadb.jdbc.Driver");
        dbConnection = DriverManager.getConnection(infoConnection, user, pwd);
    }

    @Override
    public void close() {
        try {
            dbConnection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    
    @Override
    public Utilisateur getUtilisateur(int id) {
        Utilisateur selectedUser = null;
        String query = "SELECT * FROM utilisateur WHERE id = ?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);
            ResultSet result = ps.executeQuery();
            if(result.next()) {
                selectedUser = new Utilisateur(
                    id, 
                    result.getString("nom"), 
                    result.getString("prenom"), 
                    result.getString("email"), 
                    result.getString("adresse")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return selectedUser;        
    }

    @Override
    public ArrayList<Utilisateur> getAllUtilisateurs() {
        ArrayList<Utilisateur> listUsers = new ArrayList<>();
        String query = "SELECT * FROM utilisateur";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ResultSet result = ps.executeQuery();
            while(result.next()) {
                Utilisateur currentUser = new Utilisateur(
                    result.getInt("id"), 
                    result.getString("nom"), 
                    result.getString("prenom"), 
                    result.getString("email"), 
                    result.getString("adresse")
                );
                listUsers.add(currentUser);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listUsers;
    }

    @Override
    public boolean createUtilisateur(Utilisateur utilisateur) {
        String query = "INSERT INTO utilisateur (nom, prenom, email, adresse) VALUES (?, ?, ?, ?)";
        int nbRowModified = 0;
        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getPrenom());
            ps.setString(3, utilisateur.getEmail());
            ps.setString(4, utilisateur.getAdresse());
            nbRowModified = ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nbRowModified == 1;
    }

    @Override
    public boolean deleteUtilisateur(int id) {
        String query = "DELETE FROM utilisateur WHERE id = ?";
        int nbRowModified = 0;
        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);
            nbRowModified = ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nbRowModified == 1;
    }

    @Override 
    public boolean updateUtilisateur(int id, String nom, String prenom, String email, String adresse) {
        String query = "UPDATE utilisateur SET nom = ?, prenom = ?, email = ?, adresse = ? WHERE id = ?";
        int nbRowModified = 0;
        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, email);
            ps.setString(4, adresse);
            ps.setInt(5, id);
            nbRowModified = ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nbRowModified == 1;
    }
}