import dao.UtilisateurDAO;
import model.Utilisateur;
import menu.MenuAdmin;
import menu.MenuUser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      JOJ DAKAR 2026");
        System.out.println("=================================");

        System.out.print("Login : ");
        String login = sc.nextLine();

        System.out.print("Mot de passe : ");
        String password = sc.nextLine();

        UtilisateurDAO dao = new UtilisateurDAO();

        Utilisateur u = dao.connexion(login, password);

        if (u != null) {

            System.out.println("\nBienvenue " + u.getNomComplet());

            if (u.getRole().equals("ADMIN")) {

                MenuAdmin admin = new MenuAdmin();
                admin.afficherMenu();

            } else {

                MenuUser user = new MenuUser();
                user.afficherMenu();

            }

        } else {

            System.out.println("Login ou mot de passe incorrect.");

        }

    }

}