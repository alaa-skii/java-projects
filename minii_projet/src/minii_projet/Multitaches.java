package minii_projet;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

import javax.swing.*;

public class Multitaches extends Thread{
	DataInputStream in;
	DataOutputStream out;
	Socket s;
	JLabel label;
	 ArrayList<Socket> clients;
	public Multitaches(Socket socket,JLabel l, ArrayList<Socket> cliente)
	{
		 s=socket;
		 label=l;
		clients=cliente;
	}
	@Override
	public void run()
	{
		 try {
			 in=new DataInputStream(s.getInputStream());
		
			 while(true)
			 {
				 
				 String msg= in.readUTF();
				 
					label.setText(msg);
		       //   out.writeUTF(msg);
					for (int i=0;i<clients.size();i++)
					{
	                    try {
	                  Socket c=clients.get(i);
	                  
	                     DataOutputStream out = new DataOutputStream(c.getOutputStream());
	                  
	                  out.writeUTF(msg);
	                    } catch (Exception e) {
	                        e.printStackTrace();
	                    }
	                }
		 
		 }
		 }
		 catch (IOException e) {
				
				e.printStackTrace();
			}
	}

}
