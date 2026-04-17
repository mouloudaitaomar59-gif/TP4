package tp4_java;

public class TestBanque {
    public static void main(String[] args) {
        Compte[] comptes = new Compte[4];

        comptes[0] = new CompteCourant("1", "MOULOUD", 3000, 500);
        comptes[1] = new CompteEpargne("2", "AIT", 2000, 1);
        comptes[2] = new ComptePremium("3", "AOMAR", 4000, 2000);
        comptes[3] = new CompteCourant("4", "Youssef", 6000, 1000);
        for (Compte compte : comptes) {
            compte.deposer(500);
            compte.retirer(200);
            compte.afficher();
            System.out.println();
        }
        for (Compte compte : comptes) {
            if (compte instanceof CompteEpargne) {
                System.out.println("Compte Epargne:");
                compte.afficher();
                System.out.println();
            }
        }

        // Downcasting
        Compte c = new CompteEpargne("6", "mouloud", 1000, 3);// OK
        // CompteCourant cc = (CompteCourant) c; erreur
    }
}