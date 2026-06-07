package Mini_projet;

public class Etudiant extends Personne {
	protected int numéroInscription;
	protected double moyenne;
	protected String niveau;
	protected int groupe;
	
public Etudiant(String nom,String prénom,int dateNaissance,String adresse,int numéroInscription,double moyenne,int groupe, String niveau)
{
	super(nom,prénom,dateNaissance,adresse);
	this.numéroInscription=numéroInscription;
	this.moyenne=moyenne;
	this.niveau=niveau;
	this.groupe=groupe;
}
public double getMoyenne()
{
	return this.moyenne;
}
public void setMoyenne(double moyenne)
{
	this.moyenne=moyenne;
}
public boolean estAdmis() {
	if(moyenne>=10) {
	return true;
}else {
	return false;
}

/////return moyenne>=10; ou return true
}
public void changerGroupe(int g) {
	groupe=g;
}


}
