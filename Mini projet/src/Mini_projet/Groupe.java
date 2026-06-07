package Mini_projet;
import java.util.ArrayList;
public class Groupe  {
protected int numéro;
protected String niveau;
ArrayList<Etudiant> etudiants=new ArrayList<Etudiant>();;//etudiants est le nom de variable telle que niveau et numéro
public Groupe(int numéro,String niveau)
{
	this.numéro=numéro;
	this.niveau=niveau;

}
public void setNuméro(int numéro)
{
	this.numéro=numéro;
}
public int getNuméro()
{
	return this.numéro;
}
public void setNiveau(String niveau)
{
	this.niveau=niveau;
}
public String getNiveau()
{
	return this.niveau;
}
public void afficherEtudiants ()
{
	int i;
	for(i=0;i<etudiants.size();i++) {
		
		 System.out.println("l'etudiant numéro : "+ (i+1) +" est "+etudiants.get(i));
	}
}
public int calculerNbrEtudiant()
{
	return etudiants.size();
}
public boolean chercherEtudiants(Etudiant e) {
	for(int i=1;i<=etudiants.size();i++) {
		if((etudiants.get(i)).equals(e))
		{
			return true;
		}
	}
	return false;
}
public void ajouterEtudiant(Etudiant e)
{
	etudiants.add(e);
}
public void supprimerEtudiant(Etudiant e)
{
	etudiants.remove(e);
}
public int calculernbrEtudiantAdmis() {
	int cmpt=0;

	for(int i=1;i<=etudiants.size();i++)
	{
		if(etudiants.get(i).estAdmis()) {
			cmpt++;
		}
		
}
return cmpt;

}
public Etudiant majorGroupe()
{
	Etudiant major = etudiants.get(0);//nous avans début avec le premiere etudiant

	for(int i=0;i<etudiants.size();i++)
	{
		if (etudiants.get(i).getMoyenne() > major.getMoyenne()) {
            major = etudiants.get(i);
        }
	}
	return major;
}

}
