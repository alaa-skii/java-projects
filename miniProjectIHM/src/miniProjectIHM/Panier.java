package miniProjectIHM;
import java.util.*;
import javax.swing.*;
import java.awt.*;
public class Panier {
	Produit produit;
	int nmbrQuantity;
	int taltalDeQuantity;
	private int prixAll=0;
	ArrayList<Produit> produitsChoisir;
public Panier()
{
	produitsChoisir=new ArrayList<Produit>();
}
public void setProduitToPanier(Produit p)
{
	if (!produitsChoisir.contains(p)) { // Ì Õﬁﬁ ≈–« ﬂ«‰ „ÊÃÊœ „”»ﬁ«
        produitsChoisir.add(p);
    } else {
        // ≈–« ﬂ«‰ „ÊÃÊœ° Ì„ﬂ‰ “Ì«œ… «·ﬂ„Ì…
     JOptionPane.showMessageDialog(null,"produit deja existe","error",JOptionPane.ERROR_MESSAGE);
    }
}
public ArrayList<Produit> getProduitsChoisir()
{
	return produitsChoisir;
}
public void setPrixTotalDeProduit(int prixTotale)
{
	prixAll=prixAll+prixTotale;
}

public int getPrixTotaleDeAllProduits()
{
	return prixAll;
}
public void resetPrixTotale()
{
	prixAll=0;
}
public void setProduitSelectedInformation(Produit p,int nbrq,int totalQuantity)
{
	produit=p;
	nmbrQuantity=nbrq;
	taltalDeQuantity=totalQuantity;
}
public int getNbrq()
{
	return nmbrQuantity;
}
public int getTotaleQuantity()
{
	return taltalDeQuantity;
}
}
