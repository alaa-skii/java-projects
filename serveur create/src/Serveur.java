import java.io.*;
import java.net.*;

public class Serveur {

	public Serveur()
	{
		try {
			ServerSocket ss=new ServerSocket(12);
			System.out.println("waiting....");
			Socket s=ss.accept();
			System.out.println("accept friend ");
			BufferedReader in=new BufferedReader(new InputStreamReader(s.getInputStream()));
			String line=in.readLine();
			System.out.println("mohamed:"+line);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		
new Serveur();
	}

}
