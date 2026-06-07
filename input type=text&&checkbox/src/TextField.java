import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.ImageIcon;
import java.awt.*;
public class TextField {
	public static void main(String[] args)
	{
		JFrame frame=new JFrame();
		JLabel label=new JLabel();
		JLabel label2=new JLabel();
		JButton button=new JButton("submit");
		JButton button2=new JButton("check");
	//	frame.setSize(new Dimension(500,500));
		//button.setFocusable(false);
		frame.setLayout(new FlowLayout());
JTextField field=new JTextField();
//field.setBounds(50,50,100,100);
field.setPreferredSize(new Dimension(300,40));
field.setText("ecrire ici");
frame.add(button);
frame.add(field);
frame.add(label);
frame.getContentPane().setBackground(Color.RED);
button.addActionListener(e->{
	
	label.setText(field.getText());
	label.setBackground(Color.BLACK);
	label.setForeground(Color.green);
	label.setOpaque(true);
	label.setBounds(50,50,300,40);
	frame.setVisible(true);
	frame.pack();
});
JCheckBox box=new JCheckBox();
box.setText("english");
box.setFocusable(false);
frame.add(box);
frame.add(button2);
frame.add(label2);
ImageIcon LastVrai =new ImageIcon("9135401.png");
ImageIcon LastFaux =new ImageIcon("لقطة شاشة 2025-07-24 160810.png");
Image newVrai = LastVrai.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);//تثبيت الحجم ربما
Image newFaux = LastFaux.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
ImageIcon vrai=new ImageIcon(newVrai);
ImageIcon faux=new ImageIcon(newFaux);
//box.setIcon(faux);
button2.addActionListener(e->{
	System.out.println(box.isSelected());
	if(box.isSelected()==true)
	{
		label2.setIcon(vrai);
	}
	else {
		label2.setIcon(faux);
	}
	frame.pack();
});
frame.pack();
frame.setVisible(true);
}
}


