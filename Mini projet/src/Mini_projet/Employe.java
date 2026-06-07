package Mini_projet;
public class Employe extends Personne {
	protected String fonction;
	protected double salaire;
public Employe(String nom,String prénom,int dateNaissance,String adresse,double salaire,String fonction)
{
	super(nom,prénom,dateNaissance,adresse);
	this.fonction=fonction;
	this.salaire=salaire;
}
public void setFonction(String fonction)
{
	this.fonction=fonction;
}
public String getFonction() {
	return this.fonction;
}
public void setSalaire(int salaire)
{
	this.salaire=salaire;
}
public double getSalaire() {
	return this.salaire;
}
public double calculerSalaireAnnuel() {
	return salaire*12;
}


}
