package boxLayout;
import java.awt.*;
import javax.swing.*;
public class Borderlayout extends JFrame{
public Borderlayout()
{
	
	JPanel panel=new JPanel();
	panel.setLayout(new BorderLayout());
	JButton button1=new JButton();
	JButton button2=new JButton();
	JButton button3=new JButton();
	JButton button4=new JButton();
	JButton button5=new JButton();
	
	button5.setPreferredSize(new Dimension(100,100));
	panel.add(button1,BorderLayout.CENTER);
	panel.add(button5,BorderLayout.NORTH);
	panel.add(button2,BorderLayout.SOUTH);
	panel.add(button3,BorderLayout.WEST);
	panel.add(button4,BorderLayout.EAST);

	
	
	
	this.add(panel);
	this.pack();
	this.setVisible(true);
}
	public static void main(String[] args) {
		
		new Borderlayout();
	}

}
