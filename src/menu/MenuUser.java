package menu;

import dao.AthleteDAO;
import dao.CompetitionDAO;
import dao.DisciplineDAO;
import dao.PaysDAO;
import dao.ResultatDAO;

import model.Athlete;
import model.Competition;
import model.Discipline;
import model.Pays;
import model.Resultat;

import java.util.Scanner;

public class MenuUser {

    public void afficherMenu() {

        Scanner sc = new Scanner(System.in);

        PaysDAO paysDAO = new PaysDAO();
        DisciplineDAO disciplineDAO = new DisciplineDAO();
        AthleteDAO athleteDAO = new AthleteDAO();
        CompetitionDAO competitionDAO = new CompetitionDAO();
        ResultatDAO resultatDAO = new ResultatDAO();

        int choix;

        do {

            System.out.println("\n========== MENU UTILISATEUR ==========");
            System.out.println("1. Voir les pays");
            System.out.println("2. Voir les disciplines");
            System.out.println("3. Voir les athlètes");
            System.out.println("4. Voir les compétitions");
            System.out.println("5. Voir les résultats");
            System.out.println("0. Déconnexion");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();

            switch (choix) {

                case 1:

                    for (Pays p : paysDAO.afficher()) {

                        System.out.println("------------------------");
                        System.out.println("Id : " + p.getIdPays());
                        System.out.println("Nom : " + p.getNomPays());
                        System.out.println("Continent : " + p.getContinent());

                    }

                    break;

                case 2:

                    for (Discipline d : disciplineDAO.afficher()) {

                        System.out.println("------------------------");
                        System.out.println("Id : " + d.getIdDiscipline());
                        System.out.println("Nom : " + d.getNomDiscipline());
                        System.out.println("Description : " + d.getDescription());

                    }

                    break;

                case 3:

                    for (Athlete a : athleteDAO.afficher()) {

                        System.out.println("------------------------");
                        System.out.println("Id : " + a.getIdAthlete());
                        System.out.println("Nom : " + a.getNom());
                        System.out.println("Prénom : " + a.getPrenom());

                    }

                    break;

                case 4:

                    for (Competition c : competitionDAO.afficher()) {

                        System.out.println("------------------------");
                        System.out.println("Id : " + c.getIdCompetition());
                        System.out.println("Nom : " + c.getNomCompetition());
                        System.out.println("Lieu : " + c.getLieu());

                    }

                    break;

                case 5:

                    for (Resultat r : resultatDAO.afficher()) {

                        System.out.println("------------------------");
                        System.out.println("Id : " + r.getIdResultat());
                        System.out.println("Athlète : " + r.getIdAthlete());
                        System.out.println("Compétition : " + r.getIdCompetition());
                        System.out.println("Score : " + r.getScore());
                        System.out.println("Rang : " + r.getRang());

                    }

                    break;

                case 0:

                    System.out.println("Déconnexion...");
                    break;

                default:

                    System.out.println("Choix invalide.");

            }

        } while (choix != 0);

    }

}