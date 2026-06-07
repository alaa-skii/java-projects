package exo2siri2;
public class Bus extends Vehicule{
	int nbrVoyageur;
	int maxVoyageur;
	public Bus(int nbrVoyageur,int maxVoyageur,String matricule,int annee,String marque) {
		super(matricule,annee,marque);
		this.nbrVoyageur=nbrVoyageur;
		this.maxVoyageur=maxVoyageur;
	}
	public void monter(int add){
		if(maxVoyageur>nbrVoyageur) {
			nbrVoyageur=+add;
		}else {
			System.out.println("désolée le BUS est plein");
		}
	}
	public void descendre(int sub){
		if(maxVoyageur<nbrVoyageur) {
			nbrVoyageur=-sub;
		}else {
			System.out.println("regarde si il existe des place dans se bus");
		}
	}
}
