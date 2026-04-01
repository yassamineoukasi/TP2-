package tp;

public class Main {
	public static void main(String[] args) {
		Banque b = new Banque("MarocBank" , 1500);
		CompteBancaire c1 = new CompteBancaire("yassamine" , 3000000 , 500);
		CompteBancaire c2 = new CompteBancaire("zakariae" , 100000000 , 500);
		CompteBancaire c3 = new CompteBancaire("kid" , 1000000 , 500);
		
		b.ajouterCompte(c1);
		b.ajouterCompte(c2);
		b.ajouterCompte(c3);
		
		c1.deposer(300);
		c1.retirer(5000);
		c2.virementVers(c3, 2000);
		
		b.afficherTous();
		
		c2.calculerSoldeAvecInterets();
        c2.calculerSoldeAvecInterets(0.015);
		
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel: " + CompteBancaire.getTauxInteretAnnuel());

	}	
}
