import java.net.*;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Client {
	JFrame frame;
	JLabel label;
	JButton button;
	JTextField textField;
	Socket s;
	DataInputStream in;
	DataOutputStream out;
	public Client() {
		//socket
		try {
			s=new Socket("127.0.0.1",1026);
			System.out.println("client conecte ");
			in=new DataInputStream(s.getInputStream());
			out=new DataOutputStream(s.getOutputStream());
		}
		catch(Exception e)
		{
			System.out.println("error");
		}
		//frame
		frame=new JFrame();
		frame.setLayout(null);
		frame.setTitle("client");
		frame.setSize(new Dimension(1000,600));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//label
		label=new JLabel();
		label.setBounds(100,10,800,400);
		label.setText("alaa");
		label.setBackground(Color.BLACK);
		label.setOpaque(true);
	label.setFont(new Font("Arial",Font.BOLD,30));
	label.setForeground(Color.WHITE);
	
	
	
	
		frame.add(label);
		 //textField
		textField=new JTextField();
		textField.setBounds(150, 420, 300, 50);
		frame.add(textField);
		//button
		button=new JButton("envoyer");
		button.setBounds(480, 420, 110, 50);
		frame.add(button);
		//actions
		button.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e)
			{
				try {
					System.out.println("clicked");
					String msg=textField.getText();
					out.writeUTF(msg);	
				}
				catch(Exception ee)
				{
					System.out.println("error");
				}
			}
		});
		
		frame.setVisible(true);	
		
		new Thread(new Runnable() {
		    @Override
		    public void run() {
		        // ·ﬂÊœ «·–Ì Ì⁄„· ›Ì «·Œ·›Ì…
		    	while(true)
		    	{
		    		
		    	
		    	try {
		    		String msg=in.readUTF();
		    		label.setText(msg);
		    	} catch (Exception e) {
		    		System.out.println("error");
		    	}
		    }
		    }
		}).start();
	}
	
	
	public static void main(String[] args) {
new Client();
	}

}
