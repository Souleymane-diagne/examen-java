package dao;

import model.Competition;
import utils.Database;

import java.sql.*;
import java.util.ArrayList;

public class CompetitionDAO {

    private Connection con;

    public CompetitionDAO() {
        con = Database.getConnection();
    }

    // Ajouter
    public void ajouter(Competition c) {

        try {

            String sql = "INSERT INTO competition(nomCompetition,dateCompetition,lieu,idDiscipline) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNomCompetition());
            ps.setDate(2, c.getDateCompetition());
            ps.setString(3, c.getLieu());
            ps.setInt(4, c.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Compétition ajoutée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Afficher
    public ArrayList<Competition> afficher() {

        ArrayList<Competition> liste = new ArrayList<>();

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM competition");

            while (rs.next()) {

                Competition c = new Competition();

                c.setIdCompetition(rs.getInt("idCompetition"));
                c.setNomCompetition(rs.getString("nomCompetition"));
                c.setDateCompetition(rs.getDate("dateCompetition"));
                c.setLieu(rs.getString("lieu"));
                c.setIdDiscipline(rs.getInt("idDiscipline"));

                liste.add(c);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    // Modifier
    public void modifier(Competition c) {

        try {

            String sql = "UPDATE competition SET nomCompetition=?, dateCompetition=?, lieu=?, idDiscipline=? WHERE idCompetition=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNomCompetition());
            ps.setDate(2, c.getDateCompetition());
            ps.setString(3, c.getLieu());
            ps.setInt(4, c.getIdDiscipline());
            ps.setInt(5, c.getIdCompetition());

            ps.executeUpdate();

            System.out.println("Compétition modifiée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Supprimer
    public void supprimer(int id) {

        try {

            String sql = "DELETE FROM competition WHERE idCompetition=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Compétition supprimée.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}