package Mini_projet;
public class Autreprogramme {
public static void main(String[]args) {
	

Etudiant e15=new Etudiant("mohamed","morales",2004,"skikda",34121212,18.66,2,"L3_info");
Groupe g2=new Groupe(2,"L3_info");
g2.ajouterEtudiant(e15);
System.out.println("le nombre detudiant dans g2 est "+g2.calculerNbrEtudiant());

System.out.println(" dans groupe 2:");
g2.afficherEtudiants();

}
}
