package floatLayout;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.*;
import javax.swing.JFrame;
public class FloatExam {
public static void main(String[] args)
{
	JFrame frame=new JFrame();
	
	//frame.setBounds(500,400, 600, 600);
	frame.setSize(500,500);
	frame.getContentPane().setBackground(Color.BLACK);
	frame.setLayout(new FlowLayout(FlowLayout.CENTER,6,0));
	//frame.setLayout(null);
	JButton button1=new JButton();
	JButton button2=new JButton("2");
	JButton button3=new JButton("3");
	JButton button4=new JButton("4");
	JButton button5=new JButton("5");
	button1.setPreferredSize(new Dimension(100,100));
	button2.setPreferredSize(new Dimension(100,100));
	button3.setPreferredSize(new Dimension(100,100));
	button4.setPreferredSize(new Dimension(100,100));
	button5.setPreferredSize(new Dimension(100,100));
//button1.setBounds(0,0,50,50);en layout null
//button2.setBounds(50,0,50,50);
//button3.setBounds(50,50,50,50);
	button1.setText("1");
	frame.add(button1);
	frame.add(button2);
	frame.add(button3);
	frame.add(button4);
	frame.add(button5);
	frame.setVisible(true);
}
}
