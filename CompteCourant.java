package tp4_java;

public class CompteCourant extends Compte{
	private double decouvertAutorise;

	public CompteCourant(String numero,String titulaire,double solde,double decouvertAutorise) {
		super(numero,titulaire,solde);
		this.decouvertAutorise=decouvertAutorise;
	}
	public void retirer(double montant) {
		if (solde+decouvertAutorise>=montant) {
			solde-=montant;
			
		}else {System.out.println("Solde depassé découvert autorisé");}
	}
	public void afficher() {
		super.afficher();
		System.out.println("decouvertAutorise :"+decouvertAutorise);
	}
	

}
