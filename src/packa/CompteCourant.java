package packa;

public class CompteCourant extends Compte {
    private double decouvertAutorise;
    
    public CompteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }
    
    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }
    
    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
    
    @Override
    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " dh effectué (découvert autorisé).");
        } else if (montant <= 0) {
            System.out.println("Montant invalide.");
        } else {
            System.out.println("Retrait refusé : dépassement du découvert autorisé.");
        }
    }
    
    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Découvert autorisé : " + decouvertAutorise + " dh");
    }
}