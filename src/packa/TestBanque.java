package packa;

public class TestBanque {
    public static void main(String[] args) {
        // Création du tableau polymorphe
        Compte[] comptes = new Compte[4];
        
        comptes[0] = new CompteCourant("CC001", "Alice Dupont", 1000, 500);
        comptes[1] = new CompteEpargne("CE001", "Bob Martin", 5000, 2.5);
        comptes[2] = new ComptePremium("CP001", "Charlie Durand", 10000, 2000);
        comptes[3] = new CompteCourant("CC002", "Diana Lambert", -200, 1000);
        
        System.out.println("=== TEST DES COMPTES ===\n");
        
        for (Compte compte : comptes) {
            System.out.println("--- Compte " + compte.getNumero() + " ---");
            compte.afficher();
            System.out.println();
            
            compte.deposer(500);
            compte.afficher();
            System.out.println();
            
            compte.retirer(300);
            compte.afficher();
            System.out.println();
            System.out.println("--------------------\n");
        }
        
        //  Filtrage 
        System.out.println("\n=== COMPTES ÉPARGNE UNIQUEMENT ===");
        for (Compte compte : comptes) {
            if (compte instanceof CompteEpargne) {
                System.out.println("Compte épargne trouvé :");
                compte.afficher();
                System.out.println();
            }
        }
     // Code à analyser 
        Compte c = new CompteEpargne("CE002", "Emma Durand", 3000, 3.0);
        CompteCourant cc = (CompteCourant) c;
    }
    
    
}
