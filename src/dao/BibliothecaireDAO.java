package dao;

import model.Bibliothecaire;
import util.DBConnection;

import java.sql.*;

public class BibliothecaireDAO {

    private Connection conn;

    public BibliothecaireDAO() {
        this.conn = DBConnection.getConnection();
    }

    public Bibliothecaire login(String email, String motDePasse) {
        String sql = "SELECT b.id, u.nom, u.prenom, u.email, u.mot_passe, b.matricule " +
                     "FROM bibliothecaire b JOIN utilisateur u ON b.utilisateur_id = u.id " +
                     "WHERE u.email=? AND u.mot_passe=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, motDePasse);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Bibliothecaire(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("mot_passe"),
                    rs.getString("matricule")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur login bibliothécaire : " + e.getMessage());
        }
        return null;
    }
}