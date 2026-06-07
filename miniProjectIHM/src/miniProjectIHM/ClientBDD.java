package miniProjectIHM;
import java.sql.*;
public class ClientBDD {
	private Connection con;
	private Statement st;
	
	public ClientBDD()
	
	{
try 
{//la connexion avec bdd
	
	 con=DriverManager.getConnection("jdbc:ucanaccess://C:/Users/Alaad/Documents/market.accdb");
 st=con.createStatement();
System.out.println("connecte success");



} catch (SQLException e) {
	e.printStackTrace();
}
			
}
	public boolean connexion(Client c)
	{
		ResultSet res;
		try {
			res = st.executeQuery("SELECT * FROM Client");
			while(res.next())//next pass a next Row return false and stop boucle when read final row
			{
				String emailBDD=res.getString("email");
				String mtpsBDD=res.getString("password");
				String userBdd=res.getString("username");
				
				if(((c.getEmail()).equals(emailBDD))&&((c.getMtps()).equals(mtpsBDD)))
						{
					c.setUser(userBdd);
					return true;
						}
			}
		
			
		} catch (SQLException e) {
					e.printStackTrace();
		}
		return false;

		
	}
	public void nouvelleConnection(String email,String user,String mtps)
	{
		try {
			st.executeUpdate("INSERT INTO Client(username,email,password) VALUES('"+user+"','"+email+"','"+mtps+"')");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
