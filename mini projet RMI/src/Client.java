import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JTextField;
public class Client extends UnicastRemoteObject implements ClientRemote{//extends لكي يصبح كائن بعيد ويمكن تمريره لانه بدونها لايصل المساج لكل الكلاينتس

	String message="";
	String messageServer="";
	JFrame frame;
	JTextArea area;
	JTextField textField;
	JButton button;
	
	public Client()throws RemoteException
	{
		frame=new JFrame();
		 frame.setTitle("client");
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
		 //textField
		 textField=new JTextField();
		 textField.setBounds(0, 410, 400, 50);
		 textField.setFont(new Font("Arial",Font.BOLD,21));
		 frame.add(textField);
		 //button
		 button=new JButton("envoyer");
		 button.setBounds(410, 410, 100,50 );
		 frame.add(button);
		 button.addActionListener(new ActionListener()
				 {

					@Override
					public void actionPerformed(ActionEvent e) {
						 message=textField.getText();
						// area.append(message+"\n");
						
						 
						 try {
								Registry registre=LocateRegistry.getRegistry(1099);
								Operations op=(Operations)Naming.lookup("connexion");//هنا يتم الاتصال بالسرفر
								op.setMessageToServer(message);
							//	op.registreClients(this);
							//	String m=op.getMessage();
								//area.append(m+"\n");
								//op.messageAllClients();
								op.setMessageToClients(message);
							} catch (Exception e1) {
								e1.printStackTrace();
							}
						
					}
			 
				 });
		 
		 frame.setVisible(true);
	}
	

	public static void main(String[] args) {
		
		
		 try {
			 Client c=new Client();  
			 Registry registre=LocateRegistry.getRegistry(1099);
				Operations op=(Operations)Naming.lookup("connexion");//هنا يتم الاتصال بالسرفر
				op.registreClients(c);
	          
				
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	
	}


	@Override
	public void receiveMessage(String msg) throws RemoteException {
		area.append(msg+"\n");
	}
	

}
