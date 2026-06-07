import javax.swing.JFrame;
import javax.swing.ButtonGroup;
import javax.swing.JRadioButton;

import java.awt.event.*;
		import javax.swing.*;
		import java.awt.*;
public class RadioButton {

	public static void main(String[] args) {
		
		
		 JFrame frame=new JFrame();
		 frame.setSize(new Dimension(600,600));
		 frame.setLayout(new FlowLayout());
		 frame.getContentPane().setBackground(Color.blue);
		 ImageIcon image1=new ImageIcon("pizza.png");
		 ImageIcon image2=new ImageIcon("5210113.png");//mageIcon تستخددم لعرض الصورة في swing وهي صورة معدلة pae defaut
		 Image newImage1=image1.getImage().getScaledInstance(100,100,0);// كائن من نوع mage ترجعه الدالة get image وتجعل الصورة في شكلها الاولي  قبل للتعديل ثم نعدل على الصورة ب getScaledInstance,
		 Image newImage2=image2.getImage().getScaledInstance(100,100,0);
		 ImageIcon imagePizza=new ImageIcon(newImage1);
		 ImageIcon imageTacos=new ImageIcon(newImage2);
		 JRadioButton radio1=new JRadioButton();
		 JRadioButton radio2=new JRadioButton();
		 radio1.setText("pizza");
		 radio2.setText("tacos");
		 radio1.setIcon(imagePizza);
		 radio2.setIcon(imageTacos);
		 ButtonGroup group=new ButtonGroup();
		 group.add(radio1);
		 group.add(radio2);
		 frame.add(radio1);
		 frame.add(radio2);
		 
		 ActionListener listener= e->{
			 if(e.getSource()==radio1)
			 {
				 System.out.println("you choise pizza");
			 }
			 else if(e.getSource()==radio2)
			 {
				 System.out.println("you chpise tacos");
			 }
		 };
		 radio1.addActionListener(listener);
		 radio2.addActionListener(listener);
		 frame.setVisible(true);
		
	}

}
