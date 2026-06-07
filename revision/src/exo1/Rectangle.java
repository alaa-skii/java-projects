package exo1;

public class Rectangle extends Forme {
double languer;
double largeur;
public Rectangle(double languer,double largeur,int x,int y,String couleur)
{
	super(x,y,couleur);
	this.languer=languer;
	this.largeur=largeur;
}
public double surface()
{
	double s=languer*largeur;
	return s;
}
public void afficher() {
	System.out.println("le rectangle:");
	System.out.println("x: "+x+" y: "+y+" couleur: "+couleur);
	System.out.println("langeur: "+languer+" largeur: "+largeur);
	System.out.println("le surface: "+surface());
}
}
