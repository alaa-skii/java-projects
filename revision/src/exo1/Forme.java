package exo1;
public class Forme implements Affichable,Calculable  {
int x;
int y;
String couleur;
public Forme(int x,int y,String couleur) {
	this.x=x;
	this.y=y;
	this.couleur=couleur;
}
public void déplacer(int dx,int dy)
{
	x=x+dx;
	y=y+dy;
}
public void colorer()
{
	System.out.println("la couleur "+couleur);
}
	public void afficher()
	{
		System.out.println("x= "+x+" y= "+y+" sa couleur est "+couleur);
	}

	
}
