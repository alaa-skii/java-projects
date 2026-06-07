import java.net.*;
import java.io.*;
public class Client {
	PrintWriter out;
	BufferedReader in;
public Client()
{
	
	try {
		Socket s=new Socket("127.0.0.1",1025);
		System.out.println("client search");
		
		
	} catch (Exception e) {
		e.printStackTrace();
	} 
}
	public static void main(String[] args) {

	}

}
