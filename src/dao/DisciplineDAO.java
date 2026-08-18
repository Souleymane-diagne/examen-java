package dao;

import model.Discipline;
import utils.Database;

import java.sql.*;
import java.util.ArrayList;

public class DisciplineDAO {

    private Connection con;

    public DisciplineDAO() {
        con = Database.getConnection();
    }

    // Ajouter
    public void ajouter(Discipline d) {

        try {

            String sql = "INSERT INTO discipline(nomDiscipline,description) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());

            ps.executeUpdate();

            System.out.println("Discipline ajoutée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Afficher
    public ArrayList<Discipline> afficher() {

        ArrayList<Discipline> liste = new ArrayList<>();

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM discipline");

            while (rs.next()) {

                Discipline d = new Discipline();

                d.setIdDiscipline(rs.getInt("idDiscipline"));
                d.setNomDiscipline(rs.getString("nomDiscipline"));
                d.setDescription(rs.getString("description"));

                liste.add(d);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    // Modifier
    public void modifier(Discipline d) {

        try {

            String sql = "UPDATE discipline SET nomDiscipline=?, description=? WHERE idDiscipline=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getNomDiscipline());
            ps.setString(2, d.getDescription());
            ps.setInt(3, d.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Discipline modifiée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Supprimer
    public void supprimer(int id) {

        try {

            String sql = "DELETE FROM discipline WHERE idDiscipline=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Discipline supprimée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}