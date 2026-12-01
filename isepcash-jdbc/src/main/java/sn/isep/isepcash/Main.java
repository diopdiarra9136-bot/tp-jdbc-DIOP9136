package sn.isep.isepcash;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws Exception {
        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
        GestionComptes gestion = new GestionComptes(bd);

        gestion.creerTable();
        for (String colonne : gestion.colonnes()) {
            System.out.println(colonne);
        }

        Compte[] comptes = {
            new Compte("771234567", "Awa Diop", "STD", 200000),
            new Compte("781112233", "Moussa Fall", "PRM", 300000),
            new Compte("701234500", "Fatou Sarr", "MAR", 15000),
            new Compte("761010101", "Ibrahima Ndiaye", "STD", 0),
            new Compte("751112222", "Khady Ba", "PRM", 0),
            new Compte("771234567", "Doublon", "STD", 0)
        };

        try {
            for (Compte c : comptes) {
                System.out.println(gestion.ajouter(c));
            }
        } catch (SQLException e) {
            System.out.println(e.getClass().getName() + " : " + e.getMessage());
        }

        System.out.println("Depot sur 761010101 : "
                + gestion.deposer("761010101", 50000) + " ligne(s)");
        System.out.println("Depot sur 700000000 : "
                + gestion.deposer("700000000", 50000) + " ligne(s)");
        System.out.println("Nouveau titulaire : "
                + gestion.changerTitulaire("701234500", "Fatou Sarr Diallo") + " ligne(s)");
        System.out.println("Bonus PRM : "
                + gestion.bonusParType("PRM", 1000) + " ligne(s)");
        gestion.lister().forEach(System.out::println);
        System.out.println("Suppression 751112222 : "
                + gestion.supprimer("751112222") + " ligne(s)");
        System.out.println("Suppression 751112222 : "
                + gestion.supprimer("751112222") + " ligne(s)");
        gestion.deposer("701234500", -15000);
        System.out.println("Soldes nuls supprimes : " + gestion.supprimerSoldesNuls());
        gestion.lister().forEach(System.out::println);
    }
}
