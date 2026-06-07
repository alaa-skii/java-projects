package minii_projet;
import javax.swing.*;
import java.net.*;
import java.io.*;
public class ThreadClient extends Thread{
	DataInputStream in;
	Socket s;
	JLabel label;
public ThreadClient(Socket socket,JLabel l)
{
	s=socket;
	label=l;
}
@Override
public void run()
{
	try {
		in=new DataInputStream(s.getInputStream());
		while(true)
		{
		String msg=	in.readUTF();
		label.setText(msg);
		}
		
	} 
	catch (IOException e) {
		e.printStackTrace();
	}
}

}
