package dao;

import model.Resultat;
import utils.Database;

import java.sql.*;
import java.util.ArrayList;

public class ResultatDAO {

    private Connection con;

    public ResultatDAO() {
        con = Database.getConnection();
    }

    // Ajouter
    public void ajouter(Resultat r) {

        try {

            String sql = "INSERT INTO resultat(idAthlete,idCompetition,score,rang) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, r.getIdAthlete());
            ps.setInt(2, r.getIdCompetition());
            ps.setDouble(3, r.getScore());
            ps.setInt(4, r.getRang());

            ps.executeUpdate();

            System.out.println("Résultat ajouté.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Afficher
    public ArrayList<Resultat> afficher() {

        ArrayList<Resultat> liste = new ArrayList<>();

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM resultat");

            while (rs.next()) {

                Resultat r = new Resultat();

                r.setIdResultat(rs.getInt("idResultat"));
                r.setIdAthlete(rs.getInt("idAthlete"));
                r.setIdCompetition(rs.getInt("idCompetition"));
                r.setScore(rs.getDouble("score"));
                r.setRang(rs.getInt("rang"));

                liste.add(r);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    // Modifier
    public void modifier(Resultat r) {

        try {

            String sql = "UPDATE resultat SET idAthlete=?, idCompetition=?, score=?, rang=? WHERE idResultat=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, r.getIdAthlete());
            ps.setInt(2, r.getIdCompetition());
            ps.setDouble(3, r.getScore());
            ps.setInt(4, r.getRang());
            ps.setInt(5, r.getIdResultat());

            ps.executeUpdate();

            System.out.println("Résultat modifié.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Supprimer
    public void supprimer(int id) {

        try {

            String sql = "DELETE FROM resultat WHERE idResultat=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Résultat supprimé.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}