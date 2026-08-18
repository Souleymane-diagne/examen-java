package menu;

import dao.PaysDAO;
import dao.DisciplineDAO;
import dao.AthleteDAO;
import dao.CompetitionDAO;
import dao.ResultatDAO;

import model.Pays;
import model.Discipline;
import model.Athlete;
import model.Competition;
import model.Resultat;

import java.util.ArrayList;
import java.util.Scanner;
import java.sql.Date;

public class MenuAdmin {

    public void menuPays() {

        Scanner sc = new Scanner(System.in);
        PaysDAO dao = new PaysDAO();

        int choix;

        do {

            System.out.println("\n===== GESTION DES PAYS =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    Pays p = new Pays();

                    System.out.print("Nom du pays : ");
                    p.setNomPays(sc.nextLine());

                    System.out.print("Continent : ");
                    p.setContinent(sc.nextLine());

                    dao.ajouter(p);

                    break;

                case 2:

                    Pays m = new Pays();

                    System.out.print("Id du pays : ");
                    m.setIdPays(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nouveau nom : ");
                    m.setNomPays(sc.nextLine());

                    System.out.print("Nouveau continent : ");
                    m.setContinent(sc.nextLine());

                    dao.modifier(m);

                    break;

                case 3:

                    System.out.print("Id du pays à supprimer : ");
                    dao.supprimer(sc.nextInt());
                    sc.nextLine();

                    break;

                case 4:

                    ArrayList<Pays> liste = dao.afficher();

                    if (liste.isEmpty()) {

                        System.out.println("Aucun pays.");

                    } else {

                        for (Pays pays : liste) {

                            System.out.println("----------------------------");
                            System.out.println("Id : " + pays.getIdPays());
                            System.out.println("Nom : " + pays.getNomPays());
                            System.out.println("Continent : " + pays.getContinent());
                        }
                    }

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }


    public void menuDiscipline() {

        Scanner sc = new Scanner(System.in);
        DisciplineDAO dao = new DisciplineDAO();

        int choix;

        do {

            System.out.println("\n===== GESTION DES DISCIPLINES =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    Discipline d = new Discipline();

                    System.out.print("Nom de la discipline : ");
                    d.setNomDiscipline(sc.nextLine());

                    System.out.print("Description : ");
                    d.setDescription(sc.nextLine());

                    dao.ajouter(d);

                    break;

                case 2:

                    Discipline md = new Discipline();

                    System.out.print("Id de la discipline : ");
                    md.setIdDiscipline(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nouveau nom : ");
                    md.setNomDiscipline(sc.nextLine());

                    System.out.print("Nouvelle description : ");
                    md.setDescription(sc.nextLine());

                    dao.modifier(md);

                    break;

                case 3:

                    System.out.print("Id de la discipline à supprimer : ");
                    dao.supprimer(sc.nextInt());
                    sc.nextLine();

                    break;

                case 4:

                    ArrayList<Discipline> liste = dao.afficher();

                    if (liste.isEmpty()) {

                        System.out.println("Aucune discipline.");

                    } else {

                        for (Discipline discipline : liste) {

                            System.out.println("----------------------------");
                            System.out.println("Id : " + discipline.getIdDiscipline());
                            System.out.println("Nom : " + discipline.getNomDiscipline());
                            System.out.println("Description : " + discipline.getDescription());
                        }
                    }

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }


    public void menuAthlete() {

        Scanner sc = new Scanner(System.in);
        AthleteDAO dao = new AthleteDAO();

        int choix;

        do {

            System.out.println("\n===== GESTION DES ATHLETES =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    Athlete a = new Athlete();

                    System.out.print("Nom : ");
                    a.setNom(sc.nextLine());

                    System.out.print("Prénom : ");
                    a.setPrenom(sc.nextLine());

                    System.out.print("Sexe (M/F) : ");
                    a.setSexe(sc.nextLine());

                    System.out.print("Date de naissance (AAAA-MM-JJ) : ");
                    a.setDateNaissance(Date.valueOf(sc.nextLine()));

                    System.out.print("Id du pays : ");
                    a.setIdPays(sc.nextInt());

                    System.out.print("Id de la discipline : ");
                    a.setIdDiscipline(sc.nextInt());
                    sc.nextLine();

                    dao.ajouter(a);

                    break;

                case 2:

                    Athlete ma = new Athlete();

                    System.out.print("Id de l'athlète : ");
                    ma.setIdAthlete(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nouveau nom : ");
                    ma.setNom(sc.nextLine());

                    System.out.print("Nouveau prénom : ");
                    ma.setPrenom(sc.nextLine());

                    System.out.print("Nouveau sexe (M/F) : ");
                    ma.setSexe(sc.nextLine());

                    System.out.print("Nouvelle date de naissance (AAAA-MM-JJ) : ");
                    ma.setDateNaissance(Date.valueOf(sc.nextLine()));

                    System.out.print("Nouvel id du pays : ");
                    ma.setIdPays(sc.nextInt());

                    System.out.print("Nouvel id de la discipline : ");
                    ma.setIdDiscipline(sc.nextInt());
                    sc.nextLine();

                    dao.modifier(ma);

                    break;

                case 3:

                    System.out.print("Id de l'athlète à supprimer : ");
                    dao.supprimer(sc.nextInt());
                    sc.nextLine();

                    break;

                case 4:

                    ArrayList<Athlete> liste = dao.afficher();

                    if (liste.isEmpty()) {

                        System.out.println("Aucun athlète.");

                    } else {

                        for (Athlete athlete : liste) {

                            System.out.println("----------------------------");
                            System.out.println("Id : " + athlete.getIdAthlete());
                            System.out.println("Nom : " + athlete.getNom());
                            System.out.println("Prénom : " + athlete.getPrenom());
                            System.out.println("Sexe : " + athlete.getSexe());
                            System.out.println("Date de naissance : " + athlete.getDateNaissance());
                            System.out.println("Id pays : " + athlete.getIdPays());
                            System.out.println("Id discipline : " + athlete.getIdDiscipline());
                        }
                    }

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }


    public void menuCompetition() {

        Scanner sc = new Scanner(System.in);
        CompetitionDAO dao = new CompetitionDAO();

        int choix;

        do {

            System.out.println("\n===== GESTION DES COMPETITIONS =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    Competition c = new Competition();

                    System.out.print("Nom de la compétition : ");
                    c.setNomCompetition(sc.nextLine());

                    System.out.print("Date de la compétition (AAAA-MM-JJ) : ");
                    c.setDateCompetition(Date.valueOf(sc.nextLine()));

                    System.out.print("Lieu : ");
                    c.setLieu(sc.nextLine());

                    System.out.print("Id de la discipline : ");
                    c.setIdDiscipline(sc.nextInt());
                    sc.nextLine();

                    dao.ajouter(c);

                    break;

                case 2:

                    Competition mc = new Competition();

                    System.out.print("Id de la compétition : ");
                    mc.setIdCompetition(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nouveau nom : ");
                    mc.setNomCompetition(sc.nextLine());

                    System.out.print("Nouvelle date (AAAA-MM-JJ) : ");
                    mc.setDateCompetition(Date.valueOf(sc.nextLine()));

                    System.out.print("Nouveau lieu : ");
                    mc.setLieu(sc.nextLine());

                    System.out.print("Nouvel id de la discipline : ");
                    mc.setIdDiscipline(sc.nextInt());
                    sc.nextLine();

                    dao.modifier(mc);

                    break;

                case 3:

                    System.out.print("Id de la compétition à supprimer : ");
                    dao.supprimer(sc.nextInt());
                    sc.nextLine();

                    break;

                case 4:

                    ArrayList<Competition> liste = dao.afficher();

                    if (liste.isEmpty()) {

                        System.out.println("Aucune compétition.");

                    } else {

                        for (Competition competition : liste) {

                            System.out.println("----------------------------");
                            System.out.println("Id : " + competition.getIdCompetition());
                            System.out.println("Nom : " + competition.getNomCompetition());
                            System.out.println("Date : " + competition.getDateCompetition());
                            System.out.println("Lieu : " + competition.getLieu());
                            System.out.println("Id discipline : " + competition.getIdDiscipline());
                        }
                    }

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }


    public void menuResultat() {

        Scanner sc = new Scanner(System.in);
        ResultatDAO dao = new ResultatDAO();

        int choix;

        do {

            System.out.println("\n===== GESTION DES RESULTATS =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    Resultat r = new Resultat();

                    System.out.print("Id de l'athlète : ");
                    r.setIdAthlete(sc.nextInt());

                    System.out.print("Id de la compétition : ");
                    r.setIdCompetition(sc.nextInt());

                    System.out.print("Score : ");
                    r.setScore(sc.nextDouble());

                    System.out.print("Rang : ");
                    r.setRang(sc.nextInt());
                    sc.nextLine();

                    dao.ajouter(r);

                    break;

                case 2:

                    Resultat mr = new Resultat();

                    System.out.print("Id du résultat : ");
                    mr.setIdResultat(sc.nextInt());

                    System.out.print("Nouvel id de l'athlète : ");
                    mr.setIdAthlete(sc.nextInt());

                    System.out.print("Nouvel id de la compétition : ");
                    mr.setIdCompetition(sc.nextInt());

                    System.out.print("Nouveau score : ");
                    mr.setScore(sc.nextDouble());

                    System.out.print("Nouveau rang : ");
                    mr.setRang(sc.nextInt());
                    sc.nextLine();

                    dao.modifier(mr);

                    break;

                case 3:

                    System.out.print("Id du résultat à supprimer : ");
                    dao.supprimer(sc.nextInt());
                    sc.nextLine();

                    break;

                case 4:

                    ArrayList<Resultat> liste = dao.afficher();

                    if (liste.isEmpty()) {

                        System.out.println("Aucun résultat.");

                    } else {

                        for (Resultat resultat : liste) {

                            System.out.println("----------------------------");
                            System.out.println("Id : " + resultat.getIdResultat());
                            System.out.println("Id athlète : " + resultat.getIdAthlete());
                            System.out.println("Id compétition : " + resultat.getIdCompetition());
                            System.out.println("Score : " + resultat.getScore());
                            System.out.println("Rang : " + resultat.getRang());
                        }
                    }

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }


    public void afficherMenu() {

        Scanner sc = new Scanner(System.in);

        int choix;

        do {

            System.out.println("\n========== MENU ADMIN ==========");
            System.out.println("1. Gérer les pays");
            System.out.println("2. Gérer les disciplines");
            System.out.println("3. Gérer les athlètes");
            System.out.println("4. Gérer les compétitions");
            System.out.println("5. Gérer les résultats");
            System.out.println("0. Déconnexion");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    menuPays();
                    break;

                case 2:
                    menuDiscipline();
                    break;

                case 3:
                    menuAthlete();
                    break;

                case 4:
                    menuCompetition();
                    break;

                case 5:
                    menuResultat();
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