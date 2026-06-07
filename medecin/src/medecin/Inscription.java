package medecin;
import java.sql.*;
public class Inscription {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		

String url=("jdbc:ucanaccess://D:/inscription111.accdb");

Connection con=DriverManager.getConnection(url);
Statement st=con.createStatement();
//ResultSet res=st.executeQuery("SELECT....");      //       SELECT
st.executeUpdate("INSERT INTO Table1(Email,password) VALUES('killerxm611@gmail.com','alaa3131')");
	}

}
