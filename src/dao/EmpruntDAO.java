package dao;

import model.Emprunt;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {

    private Connection conn;

    public EmpruntDAO() {
        this.conn = DBConnection.getConnection();
    }
    public boolean ajouter(Emprunt e) {
        String sql = "INSERT INTO emprunt (date_emprunt, date_retour_prevue, statut, adherent_id, document_id) " +
                     "VALUES (?, ?, 'en_cours', ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(e.getDateEmprunt().getTime()));
            ps.setDate(2, new java.sql.Date(e.getDateRetourPrevue().getTime()));
            ps.setInt(3, e.getAdherentId());
            ps.setInt(4, e.getDocumentId());
            ps.executeUpdate();
            String sqlD = "UPDATE document SET disponible=false WHERE id=?";
            PreparedStatement psD = conn.prepareStatement(sqlD);
            psD.setInt(1, e.getDocumentId());
            psD.executeUpdate();

            System.out.println("✅ Emprunt ajouté !");
            return true;
        } catch (SQLException ex) {
            System.out.println("❌ Erreur ajout emprunt : " + ex.getMessage());
            return false;
        }
    }
    public boolean retourner(int empruntId) {
        try {
            String sqlGet = "SELECT document_id FROM emprunt WHERE id=?";
            PreparedStatement psGet = conn.prepareStatement(sqlGet);
            psGet.setInt(1, empruntId);
            ResultSet rs = psGet.executeQuery();
            int documentId = 0;
            if (rs.next()) documentId = rs.getInt("document_id");
            String sqlE = "UPDATE emprunt SET date_retour_effective=CURDATE(), statut='rendu' WHERE id=?";
            PreparedStatement psE = conn.prepareStatement(sqlE);
            psE.setInt(1, empruntId);
            psE.executeUpdate();
            String sqlD = "UPDATE document SET disponible=true WHERE id=?";
            PreparedStatement psD = conn.prepareStatement(sqlD);
            psD.setInt(1, documentId);
            psD.executeUpdate();

            System.out.println("✅ Retour enregistré (emprunt id=" + empruntId + ")");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur retour document : " + e.getMessage());
            return false;
        }
    }
    public List<Emprunt> getTous() {
        List<Emprunt> liste = new ArrayList<>();
        String sql = "SELECT * FROM emprunt";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Emprunt emp = new Emprunt(
                    rs.getInt("id"),
                    rs.getDate("date_emprunt"),
                    rs.getDate("date_retour_prevue"),
                    rs.getDate("date_retour_effective"),
                    rs.getString("statut"),
                    rs.getInt("adherent_id"),
                    rs.getInt("document_id")
                );
                liste.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur récupération emprunts : " + e.getMessage());
        }
        return liste;
    }
    public List<Emprunt> getParAdherent(int adherentId) {
        List<Emprunt> liste = new ArrayList<>();
        String sql = "SELECT * FROM emprunt WHERE adherent_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, adherentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Emprunt emp = new Emprunt(
                    rs.getInt("id"),
                    rs.getDate("date_emprunt"),
                    rs.getDate("date_retour_prevue"),
                    rs.getDate("date_retour_effective"),
                    rs.getString("statut"),
                    rs.getInt("adherent_id"),
                    rs.getInt("document_id")
                );
                liste.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur emprunts adhérent : " + e.getMessage());
        }
        return liste;
    }
    public List<Emprunt> getEnRetard() {
        List<Emprunt> liste = new ArrayList<>();
        String sql = "SELECT * FROM emprunt WHERE statut='en_cours' AND date_retour_prevue < CURDATE()";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Emprunt emp = new Emprunt(
                    rs.getInt("id"),
                    rs.getDate("date_emprunt"),
                    rs.getDate("date_retour_prevue"),
                    rs.getDate("date_retour_effective"),
                    rs.getString("statut"),
                    rs.getInt("adherent_id"),
                    rs.getInt("document_id")
                );
                liste.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur emprunts en retard : " + e.getMessage());
        }
        return liste;
    }
}