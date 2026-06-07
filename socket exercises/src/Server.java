import java.net.*;
import java.io.*;
public class Server {
	PrintWriter out;
	BufferedReader in;
public Server()
{
	try {
		ServerSocket ss=new ServerSocket(1025);
		Socket s=ss.accept();
		System.out.println("connexion succes");
		
	} catch (IOException e) {
		e.printStackTrace();
	}
}
	public static void main(String[] args) {
		

	}

}
