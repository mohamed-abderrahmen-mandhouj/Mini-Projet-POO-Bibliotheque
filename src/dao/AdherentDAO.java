package dao;

import model.Adherent;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdherentDAO {

    private Connection conn;

    public AdherentDAO() {
        this.conn = DBConnection.getConnection();
    }
    public boolean ajouter(Adherent a) {
        try {
            String sqlU = "INSERT INTO utilisateur (nom, prenom, email, mot_passe, type) VALUES (?, ?, ?, ?, 'adherent')";
            PreparedStatement psU = conn.prepareStatement(sqlU, Statement.RETURN_GENERATED_KEYS);
            psU.setString(1, a.getNom());
            psU.setString(2, a.getPrenom());
            psU.setString(3, a.getEmail());
            psU.setString(4, a.getMotDePasse());
            psU.executeUpdate();
            ResultSet rs = psU.getGeneratedKeys();
            int utilisateurId = 0;
            if (rs.next()) utilisateurId = rs.getInt(1);
           String sqlA = "INSERT INTO adherent (num_adherent, date_inscription, utilisateur_id) VALUES (?, ?, ?)";
            PreparedStatement psA = conn.prepareStatement(sqlA);
            psA.setString(1, a.getNumAdherent());
            psA.setDate(2, new java.sql.Date(a.getDateInscription().getTime()));
            psA.setInt(3, utilisateurId);
            psA.executeUpdate();

            System.out.println("✅ Adhérent ajouté : " + a.getNom());
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur ajout adhérent : " + e.getMessage());
            return false;
        }
    }
    public boolean modifier(Adherent a) {
        try {
            String sqlU = "UPDATE utilisateur SET nom=?, prenom=?, email=? WHERE id=" +
                          "(SELECT utilisateur_id FROM adherent WHERE id=?)";
            PreparedStatement psU = conn.prepareStatement(sqlU);
            psU.setString(1, a.getNom());
            psU.setString(2, a.getPrenom());
            psU.setString(3, a.getEmail());
            psU.setInt(4, a.getId());
            psU.executeUpdate();
            String sqlA = "UPDATE adherent SET num_adherent=? WHERE id=?";
            PreparedStatement psA = conn.prepareStatement(sqlA);
            psA.setString(1, a.getNumAdherent());
            psA.setInt(2, a.getId());
            psA.executeUpdate();

            System.out.println("✅ Adhérent modifié : " + a.getNom());
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur modification adhérent : " + e.getMessage());
            return false;
        }
    }
    public boolean supprimer(int id) {
        String sql = "DELETE FROM adherent WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Adhérent supprimé (id=" + id + ")");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Erreur suppression adhérent : " + e.getMessage());
            return false;
        }
    }
    public List<Adherent> getTous() {
        List<Adherent> liste = new ArrayList<>();
        String sql = "SELECT a.id, u.nom, u.prenom, u.email, u.mot_passe, " +
                     "a.num_adherent, a.date_inscription " +
                     "FROM adherent a JOIN utilisateur u ON a.utilisateur_id = u.id";
        try {
            Statement st  = conn.createStatement();
            ResultSet rs  = st.executeQuery(sql);
            while (rs.next()) {
                Adherent a = new Adherent(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("mot_passe"),
                    rs.getString("num_adherent"),
                    rs.getDate("date_inscription")
                );
                liste.add(a);
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur récupération adhérents : " + e.getMessage());
        }
        return liste;
    }
    public Adherent login(String email, String motDePasse) {
        String sql = "SELECT a.id, u.nom, u.prenom, u.email, u.mot_passe, " +
                     "a.num_adherent, a.date_inscription " +
                     "FROM adherent a JOIN utilisateur u ON a.utilisateur_id = u.id " +
                     "WHERE u.email=? AND u.mot_passe=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, motDePasse);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Adherent(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("mot_passe"),
                    rs.getString("num_adherent"),
                    rs.getDate("date_inscription")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur login adhérent : " + e.getMessage());
        }
        return null;
    }
}