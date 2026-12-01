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
    }
}
