package miniProjectIHM;
import java.sql.*;
public class CommandeBDD {
	private Connection con;
	private Statement st;
public CommandeBDD()
{
	try {
		con=DriverManager.getConnection("jdbc:ucanaccess://C:/Users/Alaad/Documents/market.accdb");
		st=con.createStatement();
		
	
	} catch (SQLException e) {
		e.printStackTrace();
	}
}
public void addCommande(Commande commande)
{
	try {
		st.executeUpdate("INSERT INTO commande(id_commandeur,prixTotale,livraison) VALUES('"+commande.getIdCommandeur()+"','"+commande.getPrixTotale()+"','"+commande.getLivraison()+"')");
		
	} catch (SQLException e) {
	
		e.printStackTrace();
	}
}
public int getId(Commande commande) {
    int id = 0;
    try (Statement st = con.createStatement()) {
        ResultSet rs = st.executeQuery("SELECT MAX(id_commande) FROM commande");
        if(rs.next()) {
            id = rs.getInt(1);
        }
    } catch(SQLException e) {
        e.printStackTrace();
    }
    return id;
}


}
