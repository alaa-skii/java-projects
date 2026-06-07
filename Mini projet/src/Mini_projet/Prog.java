package Mini_projet;

public class Prog {
public static void main(String[]args)
{
	Personne p1=new Personne("alaa","ammari",2004,"skikda");
	p1.identifier();
	System.out.println("l'age est : "+p1.calculerAge());
	Groupe g1=new Groupe(1,"L2_info");
	Groupe g2=new Groupe(2,"L2_info");
	Groupe g3=new Groupe(3,"L2_info");
	Etudiant e1=new Etudiant("mohamed","kabir",2004,"skikda",3601564,12.74,1,"L2_info");
	Etudiant e2=new Etudiant("akram","saghir",2005,"skikda",36015751,13.23,1,"L2_info");
	Etudiant e3=new Etudiant("ahmad","tawil",2003,"skikda",36015039,15.24,1,"L2_info");
	Etudiant e4=new Etudiant("alaa","bendali",2004,"skikda",36015546,16.94,3,"L2_info");
	Etudiant e5=new Etudiant("sohaib","farina",2002,"skikda",36015290,11.24,3,"L2_info");
	Etudiant e6=new Etudiant("mahdi","hmimsa",2003,"skikda",36015735,13.54,3,"L2_info");
	
		System.out.println("l'etudiant "+e1.getNom()+" de moyenne:"+e1.getMoyenne());
		System.out.println("l'etudiant "+e2.getNom()+" de moyenne:"+e2.getMoyenne());
		System.out.println("l'etudiant "+e3.getNom()+" de moyenne:"+e3.getMoyenne());
		System.out.println("l'etudiant "+e4.getNom()+" de moyenne:"+e4.getMoyenne());
		System.out.println("l'etudiant "+e5.getNom()+" de moyenne:"+e5.getMoyenne());
		System.out.println("l'etudiant "+e6.getNom()+" de moyenne:"+e6.getMoyenne());
		
		g3.ajouterEtudiant(e1);
		g3.ajouterEtudiant(e2);
		g3.ajouterEtudiant(e3);
		
		g1.ajouterEtudiant(e4);
		g1.ajouterEtudiant(e5);
		g1.ajouterEtudiant(e6);
		
		System.out.println("le nombre detudiant dans g1 est "+g1.calculerNbrEtudiant());
		System.out.println("le nombre detudiant dans g2 est "+g2.calculerNbrEtudiant());
		System.out.println("le nombre detudiant dans g3 est "+g3.calculerNbrEtudiant());
		System.out.println(" dans groupe 1:");
		g1.afficherEtudiants();
		System.out.println(" dans groupe 2:");
		g2.afficherEtudiants();
		System.out.println(" dans groupe 3:");
		g3.afficherEtudiants();
		
		System.out.println("le major de g3 est "+g3.majorGroupe());
		
}
	
}
