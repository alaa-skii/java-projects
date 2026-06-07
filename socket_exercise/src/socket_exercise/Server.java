package socket_exercise;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.net.*;
import java.io.*;
public class Server {
	PrintWriter out;
	BufferedReader in;
	Scanner scan;
	JFrame frame;
	JLabel label;
	JTextField textField;
	JButton button;
public Server()
{
	frame=new JFrame("server");
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLayout(null);
	frame.setSize(600,600);
	label=new JLabel();
	button=new JButton("envoyer");

	textField=new JTextField();
	textField.setBounds(0,400,300,100);

	label.setBounds(0,0,200,300);
	label.setBackground(Color.red);
	label.setOpaque(true);
	button.setBounds(300,200,200,100);
	
	
	frame.add(textField);
	frame.add(label);
	frame.add(button);
	frame.setVisible(true);
	//////////////////////////////////////////////////////////////////////////////////////////////
	try {
		
		ServerSocket ss=new ServerSocket(1025);
		while(true)
		{
			
		Socket s=ss.accept();
		System.out.println("connexion succes");
		InfiniMessages t1=new InfiniMessages(s,label);
	t1.start();
	System.out.println("perfect");
	
		}
		
		
	} catch (IOException e) {
		e.printStackTrace();
	}
}
	public static void main(String[] args) {
		
new Server();
	}

}
