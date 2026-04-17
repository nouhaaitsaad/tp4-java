package tp4_java;
public class TestBanque {

	public static void main(String[] args) {
		Compte[] c=new Compte[4];
		
		c[0] = new CompteCourant( "12", "NOUHA AIT SAAD",2000,500); 
		c[1]= new CompteEpargne("10","FATIMA AIT LAAL",1000,0.07);
		c[2]= new ComptePreminum("20","ABED SAMAD LGHANI",4000,30.20);
		c[3]= new CompteCourant("13","MEHDI FIJHE",5000,70.10);
	

	for (int i = 0; i < c.length; i++) {
		 c[i].deposer(100);
	    c[i].retirer(20);
	    c[i].afficher();
	   
	}
	
	
	System.out.println("\n Comptes Epargne :");
	
	for (int i = 0; i < c.length; i++) {
		if(c[i] instanceof CompteEpargne) {
			 c[i].afficher();
		}
	}
	
	}
}
