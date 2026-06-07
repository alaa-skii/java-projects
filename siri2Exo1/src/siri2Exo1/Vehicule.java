package siri2Exo1;
public class Vehicule {
protected int matricule;
protected int annee;
protected String marque;
public Vehicule(int matricule,int annee,String marque) {
	this.matricule=matricule;
	this.annee=annee;
	this.marque=marque;
}
public void setMatricule(){ 
	this.matricule=matricule;
}
public void setAnnee(){
	this.annee=annee;
}
public void setMarque() {
	this.marque=marque;
}
public int getMatricule() {
	return this.matricule;
}
public int getAnnee() {
	return this.annee;
}
public String getMarque() {
	return this.marque;
}
public void estPlusAncien(Vehicule autre)
{
if(annee<autre.annee)
{
	System.out.println( marque+" est trés ancienne then"+autre.marque);
}
else {
	System.out.println(marque+" est pas ancienne then "+autre.marque);
}
}
public class Camion extends Vehicule{
	protected double chargeMax;
	protected double poidsChargement;
	public Camion(double chargeMax,double poidsChargement,int matricule,int annee,String marque) {
		super(matricule,annee,marque);
		this.chargeMax=chargeMax;
	 this.poidsChargement=poidsChargement;
	 
	}
	public void charger(double addCharge) {
	if(!(addCharge+poidsChargement>=chargeMax)) {
		double a=addCharge+poidsChargement;
	     System.out.println("le camion charge "+a);
	}
	else {
		System.out.println("non charge plus de sa ");
	}
	}
	public double decharger(double subCharge) {
		double r=poidsChargement-subCharge;
		return r;
	}
	}
}
