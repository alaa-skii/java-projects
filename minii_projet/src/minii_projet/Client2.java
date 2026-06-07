package minii_projet;
import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.awt.event.*;
import java.io.*;
public class Client2 {
Socket s;
//DataInputStream in;
DataOutputStream out;
	public Client2()
	{
		
		JFrame frame=new JFrame();
		JLabel label=new JLabel();
		JButton button=new JButton("envoyer");
		JTextField textField=new JTextField();
		
		frame.setTitle("client2");
		frame.setSize(new Dimension(600,600));
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
		label.setBounds(5, 5, 400, 500);
		label.setBackground(Color.cyan);
		label.setOpaque(true);
		frame.add(label);
		
		button.setBounds(420, 515, 100, 40);
		frame.add(button);
		
		textField.setBounds(5, 515, 405, 40);
		
		frame.add(textField);
		
		
		
		try {
			 
			s=new Socket("127.0.0.1",5000);
			System.out.println("le client connect to serveur");
			
			//in=new DataInputStream(s.getInputStream());
			 out=new DataOutputStream(s.getOutputStream());
			 ThreadClient t=new ThreadClient(s,label);
t.start();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		button.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
		String msg=textField.getText();
            try {
				out.writeUTF("client2:  "+msg+"\n");
			}
            catch (IOException e1) {
				e1.printStackTrace();
			}
				
            
			}
			
		});
	}
	public static void main(String[] args) {
new Client2();
	}

}
