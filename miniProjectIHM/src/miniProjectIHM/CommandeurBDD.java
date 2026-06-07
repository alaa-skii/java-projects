package miniProjectIHM;
import java.sql.*;
public class CommandeurBDD {
	private Connection con;
	private Statement st;
	
public CommandeurBDD()
{
	try {
		con=DriverManager.getConnection("jdbc:ucanaccess://C:/Users/Alaad/Documents/market.accdb");
		st=con.createStatement();
		
	
	} catch (SQLException e) {
		e.printStackTrace();
	}
}
public void commandeurBDD(Commandeur commandeur)
{
	try {
		st.executeUpdate("INSERT INTO commandeur(nom,prenom,tel,adresse)VALUES('"+commandeur.getNom()+"','"+commandeur.getPrenom()+"','"+commandeur.getTel()+"','"+commandeur.getAdresse()+"')");
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	
}
public int getId(Commandeur commandeur)
{
	int id_commandeur=0;
	try {
		ResultSet res=st.executeQuery("SELECT Max(id_commandeur) FROM commandeur");
		if (res.next()) {
		     id_commandeur = res.getInt(1); // «·⁄„Êœ «·√Ê· „‰ «·‰ ÌÃ…
		     st.close();
				con.close();
		}
	} catch (SQLException e) {
		
		e.printStackTrace();
	}

	return id_commandeur;
	
}

}
