import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.awt.event.*;
public class ShutDown implements ActionListener {
	JButton shutDown;
	JButton restart;
	public ShutDown()
	{
		JFrame frame=new JFrame();
		frame.setLayout(null);
		frame.setSize(new Dimension(600,600));
		frame.setResizable(false);
	 shutDown=new JButton("shut down");
	shutDown.setBounds(0,200,100,40);
		frame.add(shutDown);
		 restart=new JButton("restart");
		restart.setBounds(300,200,100,40);
		frame.add(restart);
		shutDown.addActionListener(this);
		restart.addActionListener(this);
		
		
		frame.setVisible(true);
	
	}
	public static void main(String[] args) {
		new ShutDown();
	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==shutDown)
		{
			try {
			ProcessBuilder cmd=new ProcessBuilder("shutdown","-s","-t","0");
			Process process=cmd.start();
			System.out.println("system have been shut down");
			}catch(Exception x) {
				System.out.println("error shut down");
			}
		
		}
		if(e.getSource()==restart)
		{
			try {
				ProcessBuilder cmd=new ProcessBuilder("shutdown","-r","-t","0");
				Process process=cmd.start();
				System.out.println("system have been restarting");
				}catch(Exception x) {
					System.out.println("error restart");
				}
			
		}
	}

}
