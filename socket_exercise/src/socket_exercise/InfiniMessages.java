package socket_exercise;

import java.io.*;
import java.net.*;

import javax.swing.JLabel;

public class InfiniMessages extends Thread {
	BufferedReader in;
	Socket socket;
	JLabel label;
public InfiniMessages(Socket s,JLabel label)
{
	this.label=label;
	socket=s;
}
@Override
public void run()
{
	while(true)
	{
		
	
	try {
		in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
		String a=in.readLine();	
		System.out.println(a);
		label.setText(a);
		
	} catch (Exception e) {
	
		e.printStackTrace();
	}
	
}
}
}

