package minii_projet;
import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.io.*;
public class Server {

	ServerSocket ss;
	Socket s;
public Server()
{
	JFrame frame=new JFrame();
	JLabel label=new JLabel();
	JButton button=new JButton("envoyer");
	JTextField textField=new JTextField();
	
	frame.setTitle("server");
	frame.setBounds(800,0,600,600);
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
		ArrayList<Socket> clients = new ArrayList<>();

		
		ss=new ServerSocket(5000);
		System.out.println("en attend dun client");
		while(true)
		{
		s=ss.accept();
		clients.add(s);//äåÒæ ßá ÓæßÇË íÏÎá ÈÇå  äÈÚÊæ ááí ÏÎáæ ßÇãá íæÕáåã ßÇãá áíãíÓÇÌ
		System.out.println("le client est connecter");
		Multitaches t1=new Multitaches(s,label,clients);//ßí íŞÑÇ ãíÓÇÌ ÊÇÚ ÓæßÇÊ ÈÚÊ íÏÎáá áåÏí áÇßáÇÕ æíæáí ßí íÈÚÊ ãÓÇÌ íŞÏÑ íÚæÏ íÈÚÊæ á äİÓ Çáßáíæä ãäŞÏÑÔ äÈÚÊæ ááÎÑíä
		t1.start();
		}
		
	} catch (IOException e) {
		e.printStackTrace();
	}
}
	public static void main(String[] args) {
		
new Server();
	}

}
