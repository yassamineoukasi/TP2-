
package tp;
public class CompteBancaire {
	private int numero;
	private String titulaire;
	private double solde;
	private double decouvertAutorise; 
	
	private static int nbComptes = 0;
	private static double tauxInteret = 0.03;
	private static int cmptNum = 1; 
	public CompteBancaire() {
		this.numero = cmptNum++;
		this.titulaire = "inconnu";
		this.solde = 0;
		this.decouvertAutorise = 0; 
		nbComptes++;
	}
	public CompteBancaire( String titulaire , double solde , double decouvertAutorise ) {
		this.numero = cmptNum++;
		this.titulaire = titulaire;
		this.solde = solde;
		this.decouvertAutorise = decouvertAutorise;
		nbComptes++;
	}
	public String getTitulaire() {
		return titulaire;
	}
	public void setTitulaire(String titulaire) {
		if(titulaire != null && !titulaire.isEmpty()) {
			this.titulaire = titulaire;	
		}
		else {
			System.out.println("le titulaire est vide !");
		}
	}
	public double getDecouvertAutorise() {
		return decouvertAutorise;
	}
	public void setDecouvertAutorise(double decouvertAutorise) {
		if (decouvertAutorise >= 0) {
			this.decouvertAutorise = decouvertAutorise;
		}
		else {
			System.out.println("le decouvert est invalide");
		}
	}
		
	public void afficher(){
		System.out.println("numero: " + numero);
		System.out.println("titulaire: " + titulaire);
		System.out.println("solde:" + solde);
		System.out.println("decouvert autorise: " + decouvertAutorise);
	}
	public void deposer(double montant) {
		if (montant >= 0) {
			solde += montant;
		}
		else {
			System.out.println("Montant de dépÔt invalide");
		}
	}
	public void retirer(double montant) {
		if(montant > 0 && (solde - montant) >= -decouvertAutorise) {
			solde -= montant;
			System.out.println("le retrait est autorisé");
		}
		else {
			System.out.println("le retrair est refusé");
		}
	}
	public void virementVers(CompteBancaire autre , double montant) {
		if (montant > 0 && (solde - montant) >= -decouvertAutorise) {
			this.solde -= montant;
			autre.solde += montant;
		}
		else {
			System.out.println("virement impossible : montant ou solde insuffisant");
		}
	}
	public double calculerSoldeAvecInterets() {
		solde = solde + (solde * tauxInteret);
		return solde;
	}
	public double calculerSoldeAvecInterets(double bonus) {
		 double tauxTotal = tauxInteret + bonus;
		    solde = solde + (solde * tauxTotal);
		    return solde;
	}
	public static int getNbComptes() {
		return nbComptes;
	}
	public static double getTauxInteretAnnuel() {
		return tauxInteret;
	}
	public static void setTauxInteretAnnuel(double taux) {
		if(taux >= 0) {
			tauxInteret = taux;
		}
	}

}
