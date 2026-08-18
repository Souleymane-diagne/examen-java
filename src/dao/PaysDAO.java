package dao;

import model.Pays;
import utils.Database;

import java.sql.*;
import java.util.ArrayList;

public class PaysDAO {

    private Connection con;

    public PaysDAO() {
        con = Database.getConnection();
    }

    // Ajouter
    public void ajouter(Pays p) {
        try {
            String sql = "INSERT INTO pays(nomPays,continent) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());

            ps.executeUpdate();

            System.out.println("Pays ajouté avec succès.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Afficher tous les pays
    public ArrayList<Pays> afficher() {

        ArrayList<Pays> liste = new ArrayList<>();

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM pays");

            while (rs.next()) {

                Pays p = new Pays();

                p.setIdPays(rs.getInt("idPays"));
                p.setNomPays(rs.getString("nomPays"));
                p.setContinent(rs.getString("continent"));

                liste.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    // Modifier
    public void modifier(Pays p) {

        try {

            String sql = "UPDATE pays SET nomPays=?, continent=? WHERE idPays=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNomPays());
            ps.setString(2, p.getContinent());
            ps.setInt(3, p.getIdPays());

            ps.executeUpdate();

            System.out.println("Pays modifié.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Supprimer
    public void supprimer(int id) {

        try {

            String sql = "DELETE FROM pays WHERE idPays=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Pays supprimE");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}