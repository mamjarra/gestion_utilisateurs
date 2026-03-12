package dao;

import java.util.ArrayList;
import java.util.List;

import beans.Utilisateur;
import java.sql.*;
import java.util.ArrayList;
import beans.Utilisateur;

public class UtilisateurDao {
	public static ArrayList<Utilisateur> lister() {
        ArrayList<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";
        try (Statement st = BdDao.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) { 
            while (rs.next()) {
                liste.add(new Utilisateur(rs.getInt("id"), rs.getString("nom"), 
                          rs.getString("prenom"), rs.getString("login"), rs.getString("password")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    public static boolean ajouter(Utilisateur u) {
        String sql = "INSERT INTO utilisateur (nom, prenom, login, password) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = BdDao.getConnection().prepareStatement(sql)) { //
            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public static boolean modifier(Utilisateur u) {
        String sql = "UPDATE utilisateur SET nom=?, prenom=?, login=?, password=? WHERE id=?";
        try (PreparedStatement ps = BdDao.getConnection().prepareStatement(sql)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getLogin());
            ps.setString(4, u.getPassword());
            ps.setInt(5, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public static Utilisateur getById(int id) {
        String sql = "SELECT * FROM utilisateur WHERE id = ?";
        try (PreparedStatement ps = BdDao.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Utilisateur(rs.getInt("id"), rs.getString("nom"), 
                       rs.getString("prenom"), rs.getString("login"), rs.getString("password"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public static boolean supprimer(int id) {
        String sql = "DELETE FROM utilisateur WHERE id = ?";
        try (PreparedStatement ps = BdDao.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    
    
    public static Utilisateur authentifier(String login, String password) {
        String sql = "SELECT * FROM utilisateur WHERE login = ? AND password = ?";
        try (Connection conn = BdDao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Utilisateur(
                    rs.getInt("id"), 
                    rs.getString("nom"), 
                    rs.getString("prenom"), 
                    rs.getString("login"), 
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
