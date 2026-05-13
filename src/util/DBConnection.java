package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL      = "jdbc:mysql://localhost:3306/gestion_bibliotheque";
    private static final String USER     = "root";
    private static final String PASSWORD = "123amandhouj"; 

    private static Connection connection = null;
    private DBConnection() {}
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Connexion à la base de données réussie !");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver MySQL introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Erreur de connexion : " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Connexion fermée.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la fermeture : " + e.getMessage());
        }
    }
}