package tp4_java;

public class ComptePreminum  extends Compte{
	
	private double plafonRetrait;
	
	public ComptePreminum ( String numero, String  titulaire, double solde,double plafonRetrait) {
		super(numero,titulaire,solde);
		this.plafonRetrait=plafonRetrait;
	}
	
	public  void retirer(double montant) {
		if(montant<=plafonRetrait && solde>=montant){
			solde-=montant;
		}
		else {
			System.out.println("  le retrait refuser ");
		}
	}
}