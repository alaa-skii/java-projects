package socket_exercise;
import java.util.*;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.net.*;
import java.awt.Color;
import java.io.*;
public class Client {
	PrintWriter out;
	BufferedReader in;
	Scanner scan;
	JFrame frame;
	JLabel label;
	JTextField textField;
	JButton button;
	Socket s;

public Client()
{
	try {
		 s=new Socket("127.0.0.1",1025);
		System.out.println("client search");
	}
	catch(Exception ee)
	{
		ee.printStackTrace();
	}
	frame=new JFrame("client");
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
	button.addActionListener(e->{
		try {
			
			out=new PrintWriter(s.getOutputStream(),true);
			out.println(textField.getText());

			System.out.println("succes");



			} catch (Exception e1) {
			e1.printStackTrace();
			} 
	});
	
	frame.add(textField);
	frame.add(label);
	frame.add(button);
	frame.setVisible(true);
	/////////////////////////////////////////////////////////////////////////////////
	
	
}
	public static void main(String[] args) {
new Client();
	}

}
	