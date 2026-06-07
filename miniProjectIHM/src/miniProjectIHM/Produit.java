package miniProjectIHM;

public class Produit {
	private int id;
private	String name;
private	String image;
private String prix;
public Produit(int id, String name, String image, String prix)
{
	this.id=id;
	this.name=name;
	this.image=image;
	this.prix=prix;
	
}
public int getId()
{
	return id;
}
public String getName()
{
	return name;
}
public String getImage()
{
	return image;
}
public String getPrix()
{
	return prix;
}
}
