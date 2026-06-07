package miniProjectIHM;
import java.sql.*;
import java.util.ArrayList;
public class ProduitBDD {
	ArrayList<Produit>produits;
	private Connection con;
	private Statement st;
	
public ProduitBDD()
{
 try {
	con=DriverManager.getConnection("jdbc:ucanaccess://C:/Users/Alaad/Documents/market.accdb");	
	st=con.createStatement();
	System.out.println("connexion produid bdd success");
	
	
	
} catch (SQLException e) {
	
	e.printStackTrace();
}
}
public ArrayList<Produit> getAllProduits()
{
	try {
		produits=new ArrayList<Produit>();
		ResultSet res=st.executeQuery("SELECT * FROM Produit");
		while (res.next()) {
		int id=res.getInt("id_produit");
		String  name=res.getString("name");
		String prix=res.getString("prix");
		String image=res.getString("image");
			Produit p=new Produit(id,name,image,prix);
			produits.add(p);
		}
		
		
	} catch (SQLException e) {
		e.printStackTrace();
	}
	return produits;/////—Ã⁄ «·«À—Ì»Ê ··›Êﬁ «·œÌ ÌÕÊÌ ﬂ· «·„‰ Ã«  
}
}
