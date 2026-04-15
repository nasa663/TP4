package packa;

public class ComptePremium extends Compte {
    private double plafondRetrait;
    
    public ComptePremium(String numero, String titulaire, double solde, double plafondRetrait) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafondRetrait;
    }
    
    public double getPlafondRetrait() {
        return plafondRetrait;
    }
    
    public void setPlafondRetrait(double plafondRetrait) {
        this.plafondRetrait = plafondRetrait;
    }
    
    @Override
    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide.");
        } else if (montant > plafondRetrait) {
            System.out.println("Retrait refusé : montant (" + montant + " €) dépasse le plafond (" + plafondRetrait + " dh).");
        } else if (solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " dh effectué.");
        } else {
            System.out.println("Retrait refusé : solde insuffisant.");
        }
    }
}
