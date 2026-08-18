package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String URL = "jdbc:mysql://localhost:3306/joj_dakar2026";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("c bon!");
            return con;
        } catch (SQLException e) {
            System.out.println("Erreur de connexion !");
            e.printStackTrace();
            return null;
        }
    }
}