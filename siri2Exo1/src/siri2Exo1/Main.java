package siri2Exo1;

public class Main {
public static void main(String[] args)
{
	Vehicule v1=new Vehicule(360123,2004,"mercedesse" );
	Vehicule v2=new Vehicule(214474,2021,"bougati");
	Vehicule.Camion c1=new Vehicule.Camion(5100.5,25.0,244574,2019,"tal3a");
	System.out.println("le nom est" +v1.getMarque());
v1.estPlusAncien(v2);	
System.out.println("le camion aprés le déchargement est:"+c1.decharger(50.1));
}
}