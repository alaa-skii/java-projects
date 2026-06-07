package miniProjectIHM;

public class Commande {
private	int id_commandeur;
	private int prix_totale;
	private String livraison;
public Commande(int id_commandeur,int prixTotale,String livraison)
{
	this.id_commandeur=id_commandeur;
	this.prix_totale=prixTotale;
	this.livraison=livraison;
}
public int getIdCommandeur()
{
	return id_commandeur;
}
public int getPrixTotale()
{
	return prix_totale;
}
public String getLivraison()
{
	return livraison;
}
}
