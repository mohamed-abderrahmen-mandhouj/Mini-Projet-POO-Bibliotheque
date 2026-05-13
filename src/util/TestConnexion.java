package util;

public class TestConnexion {
    public static void main(String[] args) {
        DBConnection.getConnection();
        DBConnection.closeConnection();
    }
}