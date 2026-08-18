package dao;

import model.Utilisateur;
import utils.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurDAO {

    private Connection con;

    public UtilisateurDAO() {
        con = Database.getConnection();
    }

    public Utilisateur connexion(String login, String password) {

        Utilisateur u = null;

        try {

            String sql = "SELECT * FROM utilisateur WHERE login=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, login);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                u = new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNomComplet(rs.getString("nomComplet"));
                u.setLogin(rs.getString("login"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return u;
    }
}