
package tp4_java;

public class CompteCourant extends Compte {
	private double decouvertAutorise;
	
public CompteCourant (String numero,String titulaire ,double solde,double decouvertAutorise) { 
		 
		 super(numero,titulaire,solde);
		 this.decouvertAutorise=decouvertAutorise;	 
}
	
public void  retirer(double montant){
	
	super.retirer( montant);
	
	if(montant>0  && solde-montant>=-decouvertAutorise) {
		solde -=montant;
		
	}
	
	else{
		System.out.println("il dépasser le  decouvertAutorise  "   +decouvertAutorise );
	}
}
	public void afficher() {
		super.afficher();
		System.out.println(" le  decouvertAutorise :" +decouvertAutorise );
	}
}