package miniProjectIHM;
import java.sql.*;
public class CommandesProduitsBDD {
	private Connection con;
	private Statement st;
	public  CommandesProduitsBDD()
	{
		try {
			con=DriverManager.getConnection("jdbc:ucanaccess://C:/Users/Alaad/Documents/market.accdb");
			st=con.createStatement();
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	public void ajouter(CommandesProduits cp)
	{
		  try {
	            st.executeUpdate("INSERT INTO CommandesProduits(id_commande,id_produit,quantity,prixTotale)VALUES("+cp.getIdCommande()+","+cp.getIdProduit()+","+cp.getQuantity()+","+cp.getTotaleQuantity()+")");
	            st.close();
	            con.close();
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	}
	
}
