package dao;

import model.Document;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentDAO {

    private Connection conn;

    public DocumentDAO() {
        this.conn = DBConnection.getConnection();
    }
    public boolean ajouter(Document doc) {
        String sql = "INSERT INTO document (titre, auteur, type, disponible) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doc.getTitre());
            ps.setString(2, doc.getAuteur());
            ps.setString(3, doc.getType());
            ps.setBoolean(4, doc.isDisponible());
            ps.executeUpdate();
            System.out.println("✅ Document ajouté : " + doc.getTitre());
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur ajout document : " + e.getMessage());
            return false;
        }
    }
    public boolean modifier(Document doc) {
        String sql = "UPDATE document SET titre=?, auteur=?, type=?, disponible=? WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, doc.getTitre());
            ps.setString(2, doc.getAuteur());
            ps.setString(3, doc.getType());
            ps.setBoolean(4, doc.isDisponible());
            ps.setInt(5, doc.getId());
            ps.executeUpdate();
            System.out.println("✅ Document modifié : " + doc.getTitre());
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur modification document : " + e.getMessage());
            return false;
        }
    }
    public boolean supprimer(int id) {
        String sql = "DELETE FROM document WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Document supprimé (id=" + id + ")");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur suppression document : " + e.getMessage());
            return false;
        }
    }
    public List<Document> getTous() {
        List<Document> liste = new ArrayList<>();
        String sql = "SELECT * FROM document";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Document doc = new Document(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("auteur"),
                    rs.getString("type"),
                    rs.getBoolean("disponible")
                );
                liste.add(doc);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur récupération documents : " + e.getMessage());
        }
        return liste;
    }
    public List<Document> rechercher(String motCle) {
        List<Document> liste = new ArrayList<>();
        String sql = "SELECT * FROM document WHERE titre LIKE ? OR auteur LIKE ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + motCle + "%");
            ps.setString(2, "%" + motCle + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Document doc = new Document(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("auteur"),
                    rs.getString("type"),
                    rs.getBoolean("disponible")
                );
                liste.add(doc);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur recherche document : " + e.getMessage());
        }
        return liste;
    }
    public Document getParId(int id) {
        String sql = "SELECT * FROM document WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Document(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("auteur"),
                    rs.getString("type"),
                    rs.getBoolean("disponible")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur recherche par id : " + e.getMessage());
        }
        return null;
    }
}