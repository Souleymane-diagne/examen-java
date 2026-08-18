package dao;

import model.Athlete;
import utils.Database;

import java.sql.*;
import java.util.ArrayList;

public class AthleteDAO {

    private Connection con;

    public AthleteDAO() {
        con = Database.getConnection();
    }

    // Ajouter
    public void ajouter(Athlete a) {

        try {

            String sql = "INSERT INTO athlete(nom,prenom,sexe,dateNaissance,idPays,idDiscipline) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setString(3, a.getSexe());
            ps.setDate(4, a.getDateNaissance());
            ps.setInt(5, a.getIdPays());
            ps.setInt(6, a.getIdDiscipline());

            ps.executeUpdate();

            System.out.println("Athlète ajouté.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Afficher
    public ArrayList<Athlete> afficher() {

        ArrayList<Athlete> liste = new ArrayList<>();

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM athlete");

            while (rs.next()) {

                Athlete a = new Athlete();

                a.setIdAthlete(rs.getInt("idAthlete"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setSexe(rs.getString("sexe"));
                a.setDateNaissance(rs.getDate("dateNaissance"));
                a.setIdPays(rs.getInt("idPays"));
                a.setIdDiscipline(rs.getInt("idDiscipline"));

                liste.add(a);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    // Modifier
    public void modifier(Athlete a) {

        try {

            String sql = "UPDATE athlete SET nom=?, prenom=?, sexe=?, dateNaissance=?, idPays=?, idDiscipline=? WHERE idAthlete=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setString(3, a.getSexe());
            ps.setDate(4, a.getDateNaissance());
            ps.setInt(5, a.getIdPays());
            ps.setInt(6, a.getIdDiscipline());
            ps.setInt(7, a.getIdAthlete());

            ps.executeUpdate();

            System.out.println("Athlète modifié.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Supprimer
    public void supprimer(int id) {

        try {

            String sql = "DELETE FROM athlete WHERE idAthlete=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Athlète supprimé.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}