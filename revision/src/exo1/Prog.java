package exo1;

public class Prog {

	public static void main(String[] args) {
		Rectangle a=new Rectangle(5,4,30,20,"yellow");
		a.colorer();
		a.afficher();
	Calculable b=new Rectangle(6,7,20,60,"red");
	System.out.println(b.surface());
	}

}
