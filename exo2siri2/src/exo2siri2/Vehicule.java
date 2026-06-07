package exo2siri2;
public class Vehicule {
protected String matricule;
protected int annee;
protected String marque;
public Vehicule(String matricule,int annee,String marque) {
	this.matricule=matricule;
	this.annee=annee;
	this.marque=marque;
}
public void setMatricule(String matricule) {
	this.matricule=matricule;
}
public String getMatricule() {
	return this.matricule;
}
public void setAnnee(int annee) {
	this.annee=annee;
}
public int getAnnee() {
	return this.annee;
}
public void setMarque(String marque) {
	this.marque=marque;
}
public String getMarque() {
	return this.marque;
}
public boolean estPlusancien(Vehicule autre) {
	if(autre.annee>annee)
	{
		return true;
	}else {
		return false;
	}
}
public boolean estPlusancien(Vehicule v1,Vehicule v2)
{
	return v1.annee<v2.annee;//true else (false)
}


}
