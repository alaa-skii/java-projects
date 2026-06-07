import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;//UnicastRemoteObject
import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;
public class Server extends UnicastRemoteObject implements Operations{
	JFrame frame;
	JTextArea area;
	JTextField text;
	JButton button;
	String message="";
	ArrayList<ClientRemote>clients;
	
public Server() throws RemoteException
{
	clients=new ArrayList<ClientRemote>();//declaration sitout
 frame=new JFrame();
 frame.setTitle("server");
 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 frame.setSize(new Dimension(600,600));
 frame.setLayout(null);
 
 //label
 area=new JTextArea();
 area.setBackground(Color.BLACK);
 area.setForeground(Color.white);
 area.setEditable(false);
 area.setFont(new Font("Arial",Font.BOLD,21));
 area.setOpaque(true);
 area.setBounds(0, 0, 400, 400);
 frame.add(area);
 
 frame.setVisible(true);
}
	public static void main(String[] args) {
try {
	Registry registre=LocateRegistry.createRegistry(1099);
	Server s=new Server();
	Naming.rebind("connexion", s);
} catch (Exception e) {
	
	e.printStackTrace();
}

	}
	@Override
	public void setMessageToServer(String m) throws RemoteException {
		message=m;
	area.append(message+"\n");
	}
	
	@Override
	public void registreClients(ClientRemote client) throws RemoteException {
		 clients.add(client);
	        System.out.println("Client enregistré");
		
	}
	
		
	
	@Override
	public String getMessage() throws RemoteException {
		
		return message;
	}
	@Override
	public void setMessageToClients(String me) throws RemoteException {
		for(int i=0;i<clients.size();i++)
		{
			ClientRemote c = clients.get(i);
			c.receiveMessage(me);
		}
		
	}
	
		
	}
	
	
	

