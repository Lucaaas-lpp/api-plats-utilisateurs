package fr.app.repository;

import java.io.Closeable;
import java.sql.*;
import java.util.ArrayList;

import fr.app.model.Plat;

/**
 * Classe permettant d'accéder aux plats stockés dans une base de données Mariadb.
 */
public class PlatRepositoryMariadb implements PlatRepositoryInterface, Closeable {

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
    public PlatRepositoryMariadb(String infoConnection, String user, String pwd) throws java.sql.SQLException, java.lang.ClassNotFoundException {
        Class.forName("org.mariadb.jdbc.Driver");
        dbConnection = DriverManager.getConnection( infoConnection, user, pwd);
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
    public Plat getPlat(int id) {
        Plat selectedPlat = null;
        String query = "SELECT * FROM plat WHERE id = ?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);
            ResultSet result = ps.executeQuery();
            if(result.next()) {
                String name = result.getString("name");
                String description = result.getString("description");
                float price = result.getFloat("price");

                selectedPlat = new Plat(id, name, description, price);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return selectedPlat;        
    }

    @Override
    public ArrayList<Plat> getAllPlats() {
        ArrayList<Plat> listPlats;
        String query = "SELECT * FROM plat";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ResultSet result = ps.executeQuery();
            listPlats = new ArrayList<>();

            while(result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                String description = result.getString("description");
                float price = result.getFloat("price");

                Plat currentPlat = new Plat(id, name, description, price);
                listPlats.add(currentPlat);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listPlats;

    }

    @Override
    public boolean createPlat(Plat plat) {
        String query = "INSERT INTO plat (name, description, price) VALUES (?, ?, ?)";
        int nbRowModified = 0;
        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setString(1, plat.getName());
            ps.setString(2, plat.getDescription());
            ps.setFloat(3, plat.getPrice());

            nbRowModified = ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nbRowModified == 1;
    }

    @Override
    public boolean deletePlat(int id) {
        String query = "DELETE FROM plat WHERE id = ?";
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
    public boolean updatePlat(int id, String name, String description, float price) {
        String query = "UPDATE plat SET name = ?, description = ?, price = ? WHERE id = ?";
        int nbRowModified = 0;

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setFloat(3, price);
            ps.setInt(4, id);

            nbRowModified = ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nbRowModified == 1;
    }
}
