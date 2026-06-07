import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class GraphicYtDlp implements ActionListener{
	
	//String util="D:/yt-dlp.exe";
	String util = new File("yt-dlp.exe").getAbsolutePath();
	
	
	
	/*File jarFile = new File(GraphicYtDlp.class.getProtectionDomain().getCodeSource().getLocation().getPath());
	String jarDir = jarFile.getParent();
	String util = new File(jarDir, "yt-dlp.exe").getAbsolutePath();*/


	
	
	

	String download;//="D:/video telecharjer/%(title)s.%(ext)s";//%(title)s.%(ext)s
	String url;
	JFileChooser chooser;
	JFrame frame;
	JTextField text;
	JButton button1;
	JButton button2;
	JButton button3;
	JButton button4;
	JButton button5;
	JPanel panel;
	JLabel label;
	JLabel path;
GraphicYtDlp(){
	
	 frame=new JFrame();
	 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	frame.setSize(new Dimension(700,600));
	frame.setLayout(null);
	text=new JTextField();
	label=new JLabel();
	label.setBackground(Color.blue);
	label.setOpaque(true);
	label.setBounds(0,0,100,40);
	label.setText("URL");
	label.setHorizontalAlignment(JLabel.CENTER);
	label.setFont(new Font("Arial",Font.BOLD,20));
	text.setFont(new Font("Arial",Font.BOLD,20));
	label.setForeground(Color.white);
	text.setBounds(100,0,430,40);
	frame.add(label);
	frame.add(text);
	button1=new JButton("donwnload video+audio");
	button2=new JButton("height quality 1080p or 4k");
	button3=new JButton("download mp3");
	button4=new JButton("download wav");
	button1.addActionListener(this);
	button2.addActionListener(this);
	button3.addActionListener(this);
	button4.addActionListener(this);
	panel=new JPanel();
	panel.setLayout(new GridLayout(5,1,50,10) );
	panel.setBounds(50, 50, 500, 300);
panel.setBackground(Color.black);
button5=new JButton("Save in");
button5.addActionListener(e->{
	chooser=new JFileChooser();
	  chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
	int re=chooser.showSaveDialog(frame);
	if(re==0)
	{
		File selectedDir = chooser.getSelectedFile();
        download = selectedDir.getAbsolutePath() + "/%(title)s.%(ext)s";
        path.setText(download);
	}
});
button5.setBounds(550, 0, 100, 40);
	frame.add(button5);
	frame.add(panel);
	panel.add(button1);
	panel.add(button2);
	panel.add(button3);
	panel.add(button4);
	path=new JLabel();
	path.setBackground(Color.gray);
	path.setOpaque(true);
	path.setText(util);
	path.setBounds(150,400,300,50);
	
frame.add(path);
frame.setVisible(true);

}
@Override
public void actionPerformed(ActionEvent e)
{
	if(e.getSource()==button1)
	{
		
		try {
			url=text.getText();
			ProcessBuilder cmd=new ProcessBuilder(util,"-o",download,url);
			Process process=cmd.start();
			process.waitFor();
			
			
		}
		catch(Exception x)
		{
			System.out.println("error");
		}
	}
	if(e.getSource()==button2)
	{
		
		try {
			url=text.getText();
			ProcessBuilder cmd=new ProcessBuilder(util,"-f","bv+ba","-o",download,url);
			Process process=cmd.start();
			
			BufferedReader reader=new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while((line=reader.readLine())!=null)
			{
				System.out.println(line);
				
			}
			process.waitFor();
		}
		catch(Exception x)
		{
			System.out.println("error");
			
		}
	}
	if(e.getSource()==button3)
	{
		
		try {
			url=text.getText();
			ProcessBuilder cmd=new ProcessBuilder(util,"-x","--audio-format","mp3","-o",download,url);
			Process process=cmd.start();
			
			BufferedReader reader=new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while((line=reader.readLine())!=null)
			{
				System.out.println(line);
			}
			process.waitFor();
			
			
		}
		catch(Exception x)
		{
			System.out.println("error");
		}
	}
	if(e.getSource()==button4)
	{
		
		try {
			url=text.getText();
			ProcessBuilder cmd=new ProcessBuilder(util,"-x","--audio-format","wav","-o",download,url);
			Process process=cmd.start();
			
			BufferedReader reader=new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while((line=reader.readLine())!=null)
			{
				System.out.println(line);
			}
			process.waitFor();
			
		}
		catch(Exception x)
		{
			System.out.println("error");
		}
	}
	
	
}
}
