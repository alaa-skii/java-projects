import java.io.*;
import java.net.*;
public class Client {
public Client()
{
	try {
		System.out.println("client");
		Socket s=new Socket("127.0.0.1",1026);//12
	System.out.println("server open and client send requenst to server");	
	//PrintWriter out=new PrintWriter(s.getOutputStream(),true);
	//out.println("hi!! alaa where are you bro");
	
	DataOutputStream out ;
	out=new DataOutputStream(s.getOutputStream());

	out.writeUTF("aa");	
	}
	catch(Exception e)
	{
		System.out.println("error");
	}
}
	public static void main(String[] args) {
new Client();

	}

}
