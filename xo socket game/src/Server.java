import java.awt.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;

import javax.swing.*;
import java.net.*;
public class Server {
	DataInputStream in;
	DataOutputStream out;
public Server()
{
	try {
	ServerSocket ss=new ServerSocket(2004);	
	System.out.println("wait");
		Socket s=ss.accept();
		System.out.println("success");
		in=new DataInputStream(s.getInputStream());
		String message=in.readUTF();
		System.out.println(message);
		
	}catch(Exception e)
	{
		e.printStackTrace();
	}
}
	public static void main(String[] args) {
new Server();
	}

}
