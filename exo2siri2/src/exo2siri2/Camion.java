package exo2siri2;
public class Camion extends Vehicule{
	
	double chargeMax;
	double poidsChargement;
	public Camion(double chargeMax,double poidsChargement,String matricule,int annee,String marque) {
		super(matricule,annee,marque);
		this.chargeMax=chargeMax;
		this.poidsChargement=poidsChargement;
		}
	public void charger(double aug)
	{
		if(chargeMax>poidsChargement)
		{
			poidsChargement=poidsChargement+aug;
		}
		else {
			System.out.println("désolée vous avez pas une espace dans votre camion");
		}
	}
	public void decharger(double daug)
	{
	if(poidsChargement!=0) {
		poidsChargement=-daug;
	}
	else {
		System.out.println("le camion est pas charger est vide");
	}
	}
	
}