package mp3Files;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.URL;
import java.awt.event.*;
import javax.sound.sampled.*;
public class Mp3Graphic extends JFrame implements ActionListener{
	JSlider slider;
	ImageIcon image;
	ImageIcon image1;
	Clip clip;
	File file;
	JFileChooser chooser;
	JButton	button0;
	JButton button1;
	JButton button2;
	JButton button3;
	JButton button4;
	JPanel panel1;
	JPanel panel2;
	JLabel label2;
	JLabel label3;
	JLabel gif;
	JLabel label;
Mp3Graphic(){
	Image imageFrame=new ImageIcon(getClass().getResource("/wavImage.png")).getImage();
	this.setIconImage(imageFrame);
	this.setSize(new Dimension(650,690));
	this.setLayout(null);
	this.setResizable(false);
	this.setTitle("wav runner");
	//image1=new ImageIcon("back.jpg");
	image1 = new ImageIcon(getClass().getResource("/back.jpg"));
	Image image2=image1.getImage().getScaledInstance(650,690,0);
	image=new ImageIcon(image2);
	label2=new JLabel();
	label2.setIcon(image);
	label2.setBounds(0,0,650,690);
	label3=new JLabel();
label3.setText("warning:WAV files accepted");
label3.setBounds(200,5,200,20);
this.add(label3);
	panel1=new JPanel();
	panel2=new JPanel();
	panel1.setBounds(50, 110, 500, 500);
	panel1.setBackground(new Color(200,180,90));
	panel1.setLayout(null);
	
	panel2.setLayout(new FlowLayout());
	panel2.setBounds(0,400,500,100);
	panel2.setBackground(new Color(200,180,90));
	label=new JLabel();
	label.setBackground(Color.black);
	label.setOpaque(true);
	label.setBounds(20,20,460,100);
	//label.setText(fileName);
	label.setForeground(Color.green);
	label.setFont(new Font("Georgia",Font.BOLD,20));
	gif=new JLabel();
	ImageIcon gifImage1=new ImageIcon(getClass().getResource("/giphy.gif"));
	Image gifImage2=gifImage1.getImage().getScaledInstance(200, 200, 0);
	ImageIcon gifImage=new ImageIcon(gifImage2);
	
	gif.setBounds(140,70,600,400);
	gif.setIcon(gifImage);
	panel1.add(label);
	panel1.add(gif);
	panel1.add(panel2);
	slider=new JSlider(0,100,0);
	slider.setBounds(0,380,500,20);
	slider.setBackground(new Color(200,180,90));
	panel1.add(slider);
	button1=new JButton("start");
	button2=new JButton("restart");
	button3=new JButton("pause");
	button4=new JButton("exit");
	button0=new JButton("selectFile");
button0.addActionListener(eee->{
chooser=new JFileChooser();

int r=chooser.showOpenDialog(this);
if(r==0)
{
	
     try {
    	 file = chooser.getSelectedFile();
    	 label.setText(file.getName());
    	 if (clip != null && clip.isOpen()) {//مثلا كان لدينا ملف صوتي يعمل ثم قمنا ب شوزر لو لم نضع هدا الشرط سيتداخل الصوتان وبالتالي هدا الشرط يتأكد ادا كان هناك ملف قديم يعمل و ليس فارغ نوقفه 
            
    		 clip.close();
         }
         AudioInputStream audio = AudioSystem.getAudioInputStream(file);
         clip = AudioSystem.getClip();
         clip.open(audio);
         
         Timer timer=new Timer(100,e->{
        	 if(clip!=null && clip.isOpen())
        	 {
        	 long length=clip.getMicrosecondLength();//long = int long numbers 
        	 long position=clip.getMicrosecondPosition();
        	 int value=(int)((position*100)/length);//long to int because slider ask int only//mw9i3 //not (position/length)*1000 because long not double and when 0.375/1000 (double)0.375 =(long or int)0 and the result alwways 0
        	 slider.setValue(value);
        	
        	 }
        });
         timer.start();
         slider.addChangeListener(c->{
    		 if(clip!=null && clip.isOpen() && slider.getValueIsAdjusting())
    		 {
    			 long length=clip.getMicrosecondLength();//long = int long numbers 
            	 long position=clip.getMicrosecondPosition();
    			long result=(long)((slider.getValue()/100.0)*length);
    			clip.setMicrosecondPosition(result);
    			}
    	 });
     }
	catch(Exception ee)
	{
		System.out.println("error file choose");
	}
}

	});
	
	button1.setPreferredSize(new Dimension(70,50));
	button2.setPreferredSize(new Dimension(90,50));
	button3.setPreferredSize(new Dimension(70,50));
	button4.setPreferredSize(new Dimension(70,50));
		panel2.add(button1);
		panel2.add(button2);
		panel2.add(button3);
		panel2.add(button4);
		button0.setBounds(0,0,150,50);
		this.add(button0);
	this.add(panel1);
	this.add(label2);
	this.setVisible(true);

try {
	// file=new File("ffmpeg.wav");
	//AudioInputStream audio=AudioSystem.getAudioInputStream(file);
	 //clip=AudioSystem.getClip();
	//clip.open(audio);
	button1.addActionListener(this);
	button2.addActionListener(this);
	button3.addActionListener(this);
	button4.addActionListener(this);
	
}
catch(Exception eeee)
{
	System.out.println("error");
}
}
@Override
public void actionPerformed(ActionEvent e)
{
	
	if(e.getSource()==button1)
	{
		clip.start();
	}
	if(e.getSource()==button2)
	{
		clip.setFramePosition(0);
	}
	if(e.getSource()==button3)
	{
		clip.stop();
	}
	if(e.getSource()==button4)
	{
		clip.close();
		label.setText("");
	}
}

}
