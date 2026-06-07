import java.awt.*;
import java.io.*;

import javax.swing.*;
import java.net.*;
public class Client {
	DataInputStream in;
	DataOutputStream out;
	public Client()
	{
	try {
		Socket s=new Socket("127.0.0.1",2004);
		System.out.println("envoi..");
		out=new DataOutputStream(s.getOutputStream());
		out.writeUTF("hello bro can you start game with me?");
		out.flush();

	} catch (Exception e) {
		
		e.printStackTrace();
	} 
	}
public static void main(String[] args) {

	new Client();
}
}
