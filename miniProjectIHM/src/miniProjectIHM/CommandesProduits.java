package miniProjectIHM;

public class CommandesProduits {
	private int id_produit;
	private int id_commande;
	private int quantity;
	private int totaleQuantity;
	public  CommandesProduits(int id_produit,int id_commande,int quantity,int totaleQuantity)
	{
		this.id_commande=id_commande;
		this.id_produit=id_produit;
		this.quantity=quantity;
		this.totaleQuantity=totaleQuantity;
	}
	public int getIdCommande()
	{
		return id_commande;
	}
	public int getIdProduit()
	{
		return id_produit;
	}
	public int getQuantity()
	{
		return quantity;
	}
	public int getTotaleQuantity()
	{
		return totaleQuantity;
	}
	
}
