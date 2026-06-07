package Mini_projet;

public class Personne {
protected String nom;
protected String prénom;
protected int dateNaisance;
protected String adresse;
public Personne(String nom,String prénom,int dateNaisance,String adresse)
{
	this.nom=nom;
	this.prénom=prénom;
	this.dateNaisance=dateNaisance;
	this.adresse=adresse;
}

public String toString() {///////////////////////////////////////////////////////////////pour le string
    return "Nom: " + nom + ", Prénom: " + prénom;
}
public void setNom(String nom)
{
	this.nom=nom;
}
public String getNom()
{
	return this.nom;
}

public void setPrénom(String prénom)
{
	this.prénom=prénom;
}
public String getPrénom()
{
	return this.prénom;
}
public void setDateNaisance(int dateNaisance)
{
	this.dateNaisance=dateNaisance;
}
public int getDateNaisance()
{
	return this.dateNaisance;
}
public void setAdresse(String adresse)
{
	this.adresse=adresse;
}
public String getAdresse()
{
	return this.adresse;
}
public void identifier()
{
	System.out.println("le nom de cete personne est:"+nom);
	System.out.println("le prénom de cete personne est:"+prénom);
}
public int calculerAge()
{
	int age;
	age=2025-dateNaisance;
	return age;
}


}
