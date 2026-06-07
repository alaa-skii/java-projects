package partique_android;
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.Border;

public class Run {
public static void main(String[] args)
{
	JFrame frame=new JFrame();
	frame.setLayout(null);
	
	frame.setSize(600,600);
	frame.setTitle("alaa");
ImageIcon image=new ImageIcon("facebook.png");
frame.setIconImage(image.getImage());
frame.getContentPane().setBackground(new Color(255,255,255));
JLabel label=new JLabel();
label.setIcon(image);
label.setText("facebook");

label.setVerticalTextPosition(label.BOTTOM);
label.setHorizontalTextPosition(label.CENTER);
label.setBounds(100,100,100,100);
label.setIconTextGap(10);
label.setForeground(Color.BLUE);
Border border=BorderFactory.createLineBorder(Color.blue,3);
label.setBorder(border);
label.setHorizontalAlignment(JLabel.CENTER);
label.setVisible(false);
JPanel panel=new JPanel();
panel.setBackground(Color.black);
panel.setBounds(0,0,300,300);
panel.setLayout(null);
panel.add(label);
frame.add(panel);
//frame.add(label);
JButton button=new JButton();
button.setBounds(250,350,150,50);
button.setText("click moi");
button.setIcon(image);
button.setBackground(Color.green);
button.setHorizontalTextPosition(JButton.CENTER);
button.setVerticalTextPosition(JButton.TOP);
button.addActionListener(e->{
	System.out.println("succes");
	label.setVisible(true);
	button.setEnabled(false);
});
JPanel panel2=new JPanel();
panel2.setBackground(Color.GRAY);
panel2.setBounds(300,0,300,300);
frame.add(panel2);
panel2.setLayout(new BorderLayout(5,5));
JLabel label1=new JLabel();
JLabel label2=new JLabel();
JLabel label3=new JLabel();
JLabel label4=new JLabel();
JLabel label5=new JLabel();
JLabel label6=new JLabel();
JLabel label7=new JLabel();
label5.setLayout(new BorderLayout());
label1.setBackground(Color.yellow);
label1.setOpaque(true);
label2.setBackground(Color.green);
label2.setOpaque(true);
label3.setBackground(Color.blue);
label3.setOpaque(true);
label4.setBackground(Color.red);
label4.setOpaque(true);
label5.setBackground(Color.pink);
label5.setOpaque(true);
label6.setBackground(Color.black);
label6.setOpaque(true);
label7.setBackground(Color.MAGENTA);
label7.setOpaque(true);
Dimension d=new Dimension(50,50);
label1.setPreferredSize(d);//الحجم المفضل
label2.setPreferredSize(new Dimension(50,50));
label3.setPreferredSize(d);
label4.setPreferredSize(new Dimension(75,50));
label5.setPreferredSize(d);
label6.setPreferredSize(new Dimension(40,40));
label7.setPreferredSize(new Dimension(40,40));
panel2.add(label1,BorderLayout.NORTH);
panel2.add(label2,BorderLayout.SOUTH);
panel2.add(label3,BorderLayout.WEST);
panel2.add(label4,BorderLayout.EAST);
panel2.add(label5,BorderLayout.CENTER);
label5.add(label6,BorderLayout.NORTH);
label5.add(label7,BorderLayout.SOUTH);
frame.add(button);
frame.setVisible(true);
}
}
